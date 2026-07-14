package kz.stierlitz.cinecircle.features.auth.presentation.onBoarding

data class OnBoardingState (
    val currentPage: Int = 0,
    val pageCount: Int = 3
)

sealed interface OnBoardingIntent {
    data object NextClicked : OnBoardingIntent
    data object SkipClicked : OnBoardingIntent
    data class PageChanged(val page: Int) : OnBoardingIntent
}

sealed interface OnBoardingEffect {
    data object NavigateToAuth : OnBoardingEffect
}