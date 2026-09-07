package kz.stierlitz.cinecircle.features.auth.presentation.registration

data class RegistrationState(
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface RegistrationIntent {
    data class EmailChanged(val email: String) : RegistrationIntent
    data class UsernameChanged(val username: String) : RegistrationIntent
    data class PasswordChanged(val password: String) : RegistrationIntent
    data class ConfirmPasswordChanged(val confirmPassword: String) : RegistrationIntent
    data object LoginClicked : RegistrationIntent
    data object RegisterClicked : RegistrationIntent
}

sealed interface RegistrationEffect {
    data object NavigateToHome : RegistrationEffect
    data object NavigateToLogin : RegistrationEffect
}