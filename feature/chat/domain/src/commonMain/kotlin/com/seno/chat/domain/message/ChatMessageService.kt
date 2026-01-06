package com.seno.chat.domain.message

import com.seno.chat.domain.model.ChatMessage
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import com.seno.core.domain.util.Result

interface ChatMessageService {
    suspend fun fetchMessages(
        chatId: String,
        before: String? = null
    ): Result<List<ChatMessage>, DataError.Remote>

    suspend fun deleteMessage(messageId: String): EmptyResult<DataError.Remote>
}