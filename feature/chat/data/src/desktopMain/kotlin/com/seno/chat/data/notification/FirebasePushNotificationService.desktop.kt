package com.seno.chat.data.notification

import com.seno.chat.domain.notification.PushNotificationService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

actual class FirebasePushNotificationService :
    PushNotificationService {
    actual override fun observeDeviceToken(): Flow<String?> {
       return emptyFlow()
    }
}