package com.morozproxy

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import libv2ray.Libv2ray

object DelayTester {
    private const val TEST_URL = "https://www.gstatic.com/generate_204"

    suspend fun measure(configJson: String): Long = withContext(Dispatchers.IO) {
        try {
            val ms = Libv2ray.measureOutboundDelay(configJson, TEST_URL)
            if (ms > 0) ms else -1L
        } catch (e: Exception) {
            -1L
        }
    }
}