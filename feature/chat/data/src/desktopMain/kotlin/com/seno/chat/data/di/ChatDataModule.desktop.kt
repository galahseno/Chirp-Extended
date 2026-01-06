package com.seno.chat.data.di

import com.seno.chat.data.lifecycle.AppLifecycleObserver
import com.seno.chat.data.network.ConnectionErrorHandler
import com.seno.chat.data.network.ConnectivityObserver
import com.seno.chat.data.notification.DesktopNotifier
import com.seno.chat.data.notification.FirebasePushNotificationService
import com.seno.chat.database.DatabaseFactory
import com.seno.chat.domain.notification.PushNotificationService
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformChatDataModule = module {
    singleOf(::DatabaseFactory)
    singleOf(::ConnectionErrorHandler)
    singleOf(::ConnectivityObserver)
    singleOf(::AppLifecycleObserver)
    singleOf(::FirebasePushNotificationService) bind PushNotificationService::class
    singleOf(::DesktopNotifier)
}