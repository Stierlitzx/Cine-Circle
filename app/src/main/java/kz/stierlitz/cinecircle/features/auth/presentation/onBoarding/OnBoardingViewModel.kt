package kz.stierlitz.cinecircle.features.auth.presentation.onBoarding

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.stierlitz.cinecircle.core.presentation.BaseViewModel

class OnBoardingViewModel : BaseViewModel<OnBoardingState, OnBoardingIntent, OnBoardingEffect>() {

    override fun createInitialState(): OnBoardingState = OnBoardingState()

    override fun onIntent(intent: OnBoardingIntent) {
        when (intent) {
            is OnBoardingIntent.NextClicked -> {
                val current = state.value.currentPage
                val last = state.value.pageCount - 1
                if (current < last) {
                    setState { copy(currentPage = current + 1) }
                } else {
                    viewModelScope.launch {
                        sendEffect(OnBoardingEffect.NavigateToAuth)
                    }
                }
            }
            is OnBoardingIntent.SkipClicked -> {
                sendEffect(OnBoardingEffect.NavigateToAuth)
            }
            is OnBoardingIntent.PageChanged -> {
                setState { copy(currentPage = intent.page) }
            }
        }
    }
}