package com.seno.chat.domain.participant

import com.seno.chat.domain.model.ChatParticipant
import com.seno.core.domain.util.DataError
import com.seno.core.domain.util.EmptyResult
import com.seno.core.domain.util.Result

interface ChatParticipantRepository {
    suspend fun fetchLocalParticipant(): Result<ChatParticipant, DataError>

    suspend fun uploadProfilePicture(
        imageBytes: ByteArray,
        mimeType: String
    ): EmptyResult<DataError.Remote>

    suspend fun deleteProfilePicture(): EmptyResult<DataError.Remote>
}