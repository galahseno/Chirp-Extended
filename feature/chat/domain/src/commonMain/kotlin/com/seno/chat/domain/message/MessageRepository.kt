package com.seno.chat.domain.message

import com.seno.chat.domain.model.ChatMessage
import com.seno.chat.domain.model.ChatMessageDeliveryStatus
import com.seno.chat.domain.model.MessageWithSender
import com.seno.chat.domain.model.OutgoingNewMessage
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import com.seno.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface MessageRepository {
    suspend fun updateMessageDeliveryStatus(
        messageId: String,
        status: ChatMessageDeliveryStatus
    ): EmptyResult<DataError.Local>

    suspend fun fetchMessages(
        chatId: String,
        before: String? = null
    ): Result<List<ChatMessage>, DataError>

    suspend fun sendMessage(message: OutgoingNewMessage): EmptyResult<DataError>

    suspend fun retryMessage(messageId: String): EmptyResult<DataError>

    suspend fun deleteMessage(messageId: String): EmptyResult<DataError.Remote>

    fun getMessagesForChat(chatId: String): Flow<List<MessageWithSender>>
}