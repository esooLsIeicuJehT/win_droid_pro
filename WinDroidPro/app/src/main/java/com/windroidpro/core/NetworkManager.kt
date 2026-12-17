package com.windroidpro.core

import com.windroidpro.data.Container
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Applies Windows Internet Settings proxy preferences for a container.
 *
 * This is not a network sandbox or firewall. Applications that ignore the
 * Windows proxy settings or open sockets directly may still reach the network.
 * Do not rely on this setting to isolate untrusted Windows applications.
 */
@Singleton
class NetworkManager @Inject constructor(
    private val registryManager: RegistryManager
) {

    suspend fun configureNetworking(container: Container) {
        val internetSettingsKey = "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Internet Settings"

        if (container.enableNetworking) {
            Timber.d("Enabling networking (Winsock) for container ${container.name}")
            // Clear any proxy settings that might block connection
            registryManager.setRegistryValue(container, internetSettingsKey, "ProxyEnable", "dword:00000000")
        } else {
            Timber.w("Applying proxy-based network restriction for ${container.name}; direct connections may still work")
            // This discourages proxy-aware applications but does not block direct sockets.
            registryManager.setRegistryValue(container, internetSettingsKey, "ProxyEnable", "dword:00000001")
            registryManager.setRegistryValue(container, internetSettingsKey, "ProxyServer", "127.0.0.1:0")
        }
    }
}
