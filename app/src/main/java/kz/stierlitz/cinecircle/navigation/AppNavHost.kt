package kz.stierlitz.cinecircle.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kz.stierlitz.cinecircle.features.auth.presentation.login.LoginScreen
import kz.stierlitz.cinecircle.features.auth.presentation.onBoarding.OnBoardingScreen
import kz.stierlitz.cinecircle.features.auth.presentation.registration.RegistrationScreen

@Composable
fun AppNavHost(
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = Destination.OnBoarding.route
    ) {
        composable(route = Destination.OnBoarding.route) {
            OnBoardingScreen(onFinished = {
                navHostController.navigate(Destination.Login.route)
            })
        }

        composable(route = Destination.Login.route) {
            LoginScreen (onNextClick = {
                navHostController.navigate(Destination.Registration.route)
            })
        }

        composable(route = Destination.Registration.route) {
            RegistrationScreen(onNextClick = {
                navHostController.navigateUp()
            })
        }
    }
}