package com.windroidpro.usb

import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NativeUsbManagerTest {

    @Test
    fun readUntilResultRetriesTransientPollTimeouts() = runBlocking {
        var attempts = 0

        val result = NativeUsbManager.readUntilResult {
            attempts++
            if (attempts < 3) NativeUsbManager.READ_RETRY else 12
        }

        assertEquals(12, result)
        assertEquals(3, attempts)
    }

    @Test
    fun readUntilResultReturnsNativeErrorsWithoutRetrying() = runBlocking {
        var attempts = 0

        val result = NativeUsbManager.readUntilResult {
            attempts++
            -1
        }

        assertEquals(-1, result)
        assertEquals(1, attempts)
    }

    @Test
    fun readUntilResultStopsAfterCoroutineCancellation() = runBlocking {
        lateinit var reader: Job
        var attempts = 0

        reader = launch {
            NativeUsbManager.readUntilResult {
                attempts++
                reader.cancel()
                NativeUsbManager.READ_RETRY
            }
        }

        reader.join()

        assertTrue(reader.isCancelled)
        assertEquals(1, attempts)
    }
}
