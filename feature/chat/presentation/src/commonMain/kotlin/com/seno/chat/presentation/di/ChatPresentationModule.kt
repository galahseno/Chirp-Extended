package com.seno.chat.presentation.di

import com.seno.chat.presentation.chat_detail.ChatDetailViewModel
import com.seno.chat.presentation.chat_list.ChatListViewModel
import com.seno.chat.presentation.chat_list_detail.ChatListDetailViewModel
import com.seno.chat.presentation.create_chat.CreateChatViewModel
import com.seno.chat.presentation.manage_chat.ManageChatViewModel
import com.seno.chat.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val chatPresentationModule = module {
    viewModelOf(::ChatListDetailViewModel)
    viewModelOf(::CreateChatViewModel)
    viewModelOf(::ChatListViewModel)
    viewModelOf(::ChatDetailViewModel)
    viewModelOf(::ManageChatViewModel)
    viewModelOf(::ProfileViewModel)
}