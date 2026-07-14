package kz.stierlitz.cinecircle.features.auth.presentation.onBoarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class OnBoardingViewModel : ViewModel() {

    private val _state = MutableStateFlow(OnBoardingState())
    val state: StateFlow<OnBoardingState> = _state

    private val _effect = Channel<OnBoardingEffect>()
    val effect: Flow<OnBoardingEffect> = _effect.receiveAsFlow()

    fun onIntent(intent: OnBoardingIntent) {
        when (intent) {
            is OnBoardingIntent.NextClicked -> {
                val current = _state.value.currentPage
                val last = _state.value.pageCount - 1
                if (current < last) {
                    _state.value = _state.value.copy(currentPage = current + 1)
                } else {
                    viewModelScope.launch {
                        _effect.send(OnBoardingEffect.NavigateToAuth)
                    }
                }
            }
            is OnBoardingIntent.SkipClicked -> {
                viewModelScope.launch { _effect.send(OnBoardingEffect.NavigateToAuth) }
            }
            is OnBoardingIntent.PageChanged -> {
                _state.value = _state.value.copy(currentPage = intent.page)
            }
        }
    }
}