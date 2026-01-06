package com.seno.chat.data.lifecycle

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

actual class AppLifecycleObserver {
    /**
     * Don't disconnected websocket on desktop
     **/
    actual val isInForeground: Flow<Boolean>
        get() = flowOf(true)
}