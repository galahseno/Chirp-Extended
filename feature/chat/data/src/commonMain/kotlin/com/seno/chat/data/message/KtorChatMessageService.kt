package com.seno.chat.data.message

import com.seno.chat.data.dto.ChatMessageDto
import com.seno.chat.data.mappers.toDomain
import com.seno.chat.domain.message.ChatMessageService
import com.seno.chat.domain.model.ChatMessage
import com.seno.core.data.network.delete
import com.seno.core.data.network.get
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import com.seno.core.domain.util.Result
import com.seno.core.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.request.delete

class KtorChatMessageService(
    private val httpClient: HttpClient
): ChatMessageService {

    override suspend fun fetchMessages(
        chatId: String,
        before: String?
    ): Result<List<ChatMessage>, DataError.Remote> {
        return httpClient.get<List<ChatMessageDto>>(
            route = "/chat/$chatId/messages",
            queryParams = buildMap {
                this["pageSize"] = ChatMessageConstants.PAGE_SIZE
                if(before != null) {
                    this["before"] = before
                }
            }
        ).map { it.map { it.toDomain() } }
    }

    override suspend fun deleteMessage(messageId: String): EmptyResult<DataError.Remote> {
        return httpClient.delete(
            route = "/messages/$messageId"
        )
    }
}