package com.seno.auth.presentation.di

import com.seno.auth.presentation.email_verification.EmailVerificationViewModel
import com.seno.auth.presentation.forgot_password.ForgotPasswordViewModel
import com.seno.auth.presentation.login.LoginViewModel
import com.seno.auth.presentation.register.RegisterViewModel
import com.seno.auth.presentation.register_success.RegisterSuccessViewModel
import com.seno.auth.presentation.reset_password.ResetPasswordViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    viewModelOf(::RegisterViewModel)
    viewModelOf(::RegisterSuccessViewModel)
    viewModelOf(::EmailVerificationViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::ForgotPasswordViewModel)
    viewModelOf(::ResetPasswordViewModel)
}