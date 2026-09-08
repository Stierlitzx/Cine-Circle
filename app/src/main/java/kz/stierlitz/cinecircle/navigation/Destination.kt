package kz.stierlitz.cinecircle.navigation

sealed class Destination(val route: String) {

    data object OnBoarding : Destination(ROUTE_ON_BOARDING)
    data object Login : Destination(ROUTE_LOGIN)
    data object Registration : Destination(ROUTE_REGISTRATION)
    data object ForgotPassword : Destination(ROUTE_FORGOT_PASSWORD)
    data object HomePage: Destination(ROUTE_HOME_PAGE)

    companion object {
        private const val ROUTE_ON_BOARDING = "route_on_boarding"
        private const val ROUTE_LOGIN = "route_login"
        private const val ROUTE_REGISTRATION = "route_registration"
        private const val ROUTE_FORGOT_PASSWORD = "route_forgot_password"
        private const val ROUTE_HOME_PAGE = "route_home_page"
    }
}