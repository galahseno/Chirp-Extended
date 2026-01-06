package com.seno.chat.presentation.chat_list

import com.seno.chat.presentation.model.ChatUi
import com.seno.core.designsystem.components.avatar.ChatParticipantUi
import com.seno.core.presentation.util.UiText

data class ChatListState(
    val chats: List<ChatUi> = emptyList(),
    val error: UiText? = null,
    val localParticipant: ChatParticipantUi? = null,
    val isUserMenuOpen: Boolean = false,
    val showLogoutConfirmation: Boolean = false,
    val selectedChatId: String? = null,
    val isLoading: Boolean = false,
)