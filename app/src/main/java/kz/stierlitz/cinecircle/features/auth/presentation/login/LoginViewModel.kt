package kz.stierlitz.cinecircle.features.auth.presentation.login

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kz.stierlitz.cinecircle.core.presentation.BaseViewModel
import kz.stierlitz.cinecircle.data.api.model.LoginResponse
import kz.stierlitz.cinecircle.data.api.model.PostLogin
import kz.stierlitz.cinecircle.domain.usecases.LoginUseCase
import kz.stierlitz.cinecircle.utils.NetworkResult
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginState, LoginIntent, LoginEffect>() {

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
                val currentState = state.value

                if (currentState.email.isBlank()) {
                    sendEffect(LoginEffect.ShowError("Email cannot be empty"))
                    return
                }
                if (currentState.password.isBlank()) {
                    sendEffect(LoginEffect.ShowError("Password cannot be empty"))
                    return
                }


                login()
            }
            is LoginIntent.RegisterClicked -> {
                sendEffect(LoginEffect.NavigateToRegister)
            }
            is LoginIntent.ForgotPasswordClicked -> {
                sendEffect(LoginEffect.NavigateToForgotPassword)
            }
        }
    }

    private fun login() {
        val currentState = state.value
        val request = PostLogin(
            email = currentState.email,
            password = currentState.password
        )

        viewModelScope.launch {
            setState { copy(isLoading = true) }

            when (val result = loginUseCase.invoke(request)) {
                is NetworkResult.Success -> {
                    Log.d("checkData", "data: ${result.data}")
                    setState { copy(isLoading = false) }
                    sendEffect(LoginEffect.NavigateToHome)
                }
                is NetworkResult.Error -> {
                    Log.d("checkData", "error: ${result.message}")
                    setState { copy(isLoading = false) }
                    sendEffect(LoginEffect.ShowError(result.message ?: "Login failed"))
                }
                is NetworkResult.Loading -> {
                    //TODO
                }
            }
        }
    }
}