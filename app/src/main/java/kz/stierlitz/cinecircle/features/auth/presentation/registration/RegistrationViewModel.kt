package kz.stierlitz.cinecircle.features.auth.presentation.registration

import kz.stierlitz.cinecircle.core.presentation.BaseViewModel

class RegistrationViewModel : BaseViewModel<RegistrationState, RegistrationIntent, RegistrationEffect>() {

    override fun createInitialState(): RegistrationState = RegistrationState()

    override fun onIntent(intent: RegistrationIntent) {
        when (intent) {
            is RegistrationIntent.EmailChanged -> {
                setState { copy(email = intent.email) }
            }
            is RegistrationIntent.UsernameChanged -> {
                setState { copy(username = intent.username) }
            }
            is RegistrationIntent.PasswordChanged -> {
                setState { copy(password = intent.password) }
            }
            is RegistrationIntent.ConfirmPasswordChanged -> {
                setState { copy(confirmPassword = intent.confirmPassword) }
            }
            is RegistrationIntent.LoginClicked -> {
                sendEffect(RegistrationEffect.NavigateToLogin)
            }
            is RegistrationIntent.RegisterClicked -> {
                // @TODO
                sendEffect(RegistrationEffect.NavigateToHome)
            }
        }
    }
}