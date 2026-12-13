package com.rythim.music.utils

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class PendingIntentQueueTest {
    @Test
    fun `intent sent before collector subscribes is retained`() = runBlocking {
        val queue = PendingIntentQueue<String>()
        queue.enqueue("cold-start-deep-link")

        assertEquals("cold-start-deep-link", queue.events.first())
    }
}
