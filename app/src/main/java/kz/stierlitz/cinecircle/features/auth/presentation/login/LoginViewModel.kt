package kz.stierlitz.cinecircle.features.auth.presentation.login

import kz.stierlitz.cinecircle.core.presentation.BaseViewModel

class LoginViewModel : BaseViewModel<LoginState, LoginIntent, LoginEffect>() {

    override fun createInitialState(): LoginState = LoginState()

    override fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.EmailChanged -> {
                setState { copy(email = intent.email) }
            }
            is LoginIntent.PasswordChanged -> {
                setState { copy(password = intent.password) }
            }
            is LoginIntent.LoginClicked -> {
                // @TODO
                sendEffect(LoginEffect.NavigateToHome)
            }
            is LoginIntent.RegisterClicked -> {
                sendEffect(LoginEffect.NavigateToRegister)
            }
            is LoginIntent.ForgotPasswordClicked -> {
                sendEffect(LoginEffect.NavigateToForgotPassword)
            }
        }
    }
}