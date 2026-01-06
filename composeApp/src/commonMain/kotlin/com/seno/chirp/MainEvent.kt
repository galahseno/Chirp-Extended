package com.seno.chirp

sealed interface MainEvent {
    data object OnSessionExpired: MainEvent
}