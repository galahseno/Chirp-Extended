package com.seno.auth.presentation.login

sealed interface LoginEvent {
    data object Success: LoginEvent
}