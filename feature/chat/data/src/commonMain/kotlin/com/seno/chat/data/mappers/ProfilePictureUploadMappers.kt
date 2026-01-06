package com.seno.chat.data.mappers

import com.seno.chat.data.dto.response.ProfilePictureUploadUrlsResponse
import com.seno.chat.domain.model.ProfilePictureUploadUrls

fun ProfilePictureUploadUrlsResponse.toDomain(): ProfilePictureUploadUrls {
    return ProfilePictureUploadUrls(
        uploadUrl = uploadUrl,
        publicUrl = publicUrl,
        headers = headers
    )
}