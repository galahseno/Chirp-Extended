package com.seno.chat.data.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.seno.chat.data.chat.KtorChatService
import com.seno.chat.data.chat.OfflineFirstChatRepository
import com.seno.chat.data.chat.WebSocketChatConnectionClient
import com.seno.chat.data.message.KtorChatMessageService
import com.seno.chat.data.message.OfflineFirstMessageRepository
import com.seno.chat.data.network.ConnectionRetryHandler
import com.seno.chat.data.network.KtorWebSocketConnector
import com.seno.chat.data.notification.KtorDeviceTokenService
import com.seno.chat.data.participant.KtorChatParticipantService
import com.seno.chat.data.participant.OfflineFirstChatParticipantRepository
import com.seno.chat.database.DatabaseFactory
import com.seno.chat.domain.chat.ChatConnectionClient
import com.seno.chat.domain.chat.ChatRepository
import com.seno.chat.domain.chat.ChatService
import com.seno.chat.domain.message.ChatMessageService
import com.seno.chat.domain.message.MessageRepository
import com.seno.chat.domain.notification.DeviceTokenService
import com.seno.chat.domain.participant.ChatParticipantRepository
import com.seno.chat.domain.participant.ChatParticipantService
import kotlinx.serialization.json.Json
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformChatDataModule: Module

val chatDataModule = module {
    includes(platformChatDataModule)

    singleOf(::KtorChatParticipantService) bind ChatParticipantService::class
    singleOf(::KtorChatService) bind ChatService::class
    singleOf(::OfflineFirstChatRepository) bind ChatRepository::class
    singleOf(::OfflineFirstMessageRepository) bind MessageRepository::class
    singleOf(::WebSocketChatConnectionClient) bind ChatConnectionClient::class
    singleOf(::ConnectionRetryHandler)
    singleOf(::KtorWebSocketConnector)
    singleOf(::KtorChatMessageService) bind ChatMessageService::class
    singleOf(::OfflineFirstChatParticipantRepository) bind ChatParticipantRepository::class
    singleOf(::KtorDeviceTokenService) bind DeviceTokenService::class
    single {
        Json {
            ignoreUnknownKeys = true
        }
    }
    single {
        get<DatabaseFactory>()
            .create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
}
