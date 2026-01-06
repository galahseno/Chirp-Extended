package com.seno.chat.data.notification

import com.seno.chat.data.dto.request.RegisterDeviceTokenRequest
import com.seno.chat.domain.notification.DeviceTokenService
import com.seno.core.data.network.delete
import com.seno.core.data.network.post
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import io.ktor.client.HttpClient

class KtorDeviceTokenService(
    private val httpClient: HttpClient
): DeviceTokenService {

    override suspend fun registerToken(
        token: String,
        platform: String
    ): EmptyResult<DataError.Remote> {
        return httpClient.post(
            route = "/notification/register",
            body = RegisterDeviceTokenRequest(
                token = token,
                platform = platform
            )
        )
    }

    override suspend fun unregisterToken(token: String): EmptyResult<DataError.Remote> {
        return httpClient.delete(
            route = "/notification/$token"
        )
    }
}