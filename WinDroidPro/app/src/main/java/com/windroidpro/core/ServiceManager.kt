package com.windroidpro.core

import com.windroidpro.data.Container
import timber.log.Timber
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Applies the optional Windows service startup list for a container.
 *
 * Commands run inside the Wine environment. A successful return code means
 * the command completed; it does not guarantee that every Windows service
 * exists or is supported by the selected Wine prefix.
 */
@Singleton
class ServiceManager @Inject constructor(
    private val commandExecutor: CommandExecutor
) {

    fun startServices(container: Container) {
        if (!container.enableServices) {
            Timber.d("Service startup is disabled for container ${container.name}")
            return
        }

        val startupDir = File(
            container.prefixPath,
            "drive_c/windows/Start Menu/Programs/Startup"
        )
        if (!startupDir.exists() && !startupDir.mkdirs()) {
            throw IllegalStateException(
                "WinDroid Pro could not prepare the service startup folder for ${container.name}."
            )
        }

        val batchFile = File(startupDir, "services_startup.bat")
        val content = buildString {
            append("@echo off\r\n")
            container.servicesList.forEach { service ->
                append("net start \"")
                append(escapeQuotedArgument(service))
                append("\"\r\n")
            }
        }

        batchFile.writeText(content)
        Timber.i("Prepared the service startup list for ${container.name}")
    }

    fun startService(container: Container, serviceName: String) {
        runServiceCommand(container, serviceName, "start")
    }

    fun stopService(container: Container, serviceName: String) {
        runServiceCommand(container, serviceName, "stop")
    }

    private fun runServiceCommand(
        container: Container,
        serviceName: String,
        operation: String
    ) {
        require(serviceName.isNotBlank()) { "Enter a Windows service name first." }
        require(operation == "start" || operation == "stop") {
            "Unsupported Windows service operation."
        }

        val workingDir = File(
            container.prefixPath,
            "drive_c/windows/system32"
        ).absolutePath
        val escapedName = escapeQuotedArgument(serviceName)
        val exitCode = commandExecutor.execute(
            "net",
            "$operation \"$escapedName\"",
            workingDir
        )

        if (exitCode == 0) {
            Timber.i("Windows service command completed: $operation")
            return
        }

        val message = "WinDroid Pro could not $operation the requested Windows service " +
            "in ${container.name}. The Wine command returned exit code $exitCode."
        Timber.e(message)
        throw IllegalStateException(message)
    }

    private fun escapeQuotedArgument(value: String): String =
        value.replace("\\", "\\\\").replace("\"", "\\\"")
}
