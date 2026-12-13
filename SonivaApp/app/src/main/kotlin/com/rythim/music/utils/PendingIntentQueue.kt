/**
 * Rythim Music Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.rythim.music.utils

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

/** Buffers Android intents received before the Compose navigation collector is ready. */
internal class PendingIntentQueue<T : Any> {
    private val channel = Channel<T>(Channel.UNLIMITED)
    val events = channel.receiveAsFlow()

    fun enqueue(intent: T) {
        check(channel.trySend(intent).isSuccess)
    }

}
