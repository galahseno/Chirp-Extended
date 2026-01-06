package com.seno.chat.domain.chat

import com.seno.chat.domain.model.ChatMessage
import com.seno.chat.domain.model.ConnectionState
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface ChatConnectionClient {
    val chatMessages: Flow<ChatMessage>
    val connectionState: StateFlow<ConnectionState>
}