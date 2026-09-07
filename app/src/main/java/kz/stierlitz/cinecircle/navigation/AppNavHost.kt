package kz.stierlitz.cinecircle.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kz.stierlitz.cinecircle.features.auth.presentation.forgotPassword.ForgotPasswordScreen
import kz.stierlitz.cinecircle.features.auth.presentation.login.LoginScreen
import kz.stierlitz.cinecircle.features.auth.presentation.onBoarding.OnBoardingScreen
import kz.stierlitz.cinecircle.features.auth.presentation.registration.RegistrationScreen

@Composable
fun AppNavHost(
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = Destination.Registration.route //OnBoarding.route
    ) {
        composable(route = Destination.OnBoarding.route) {
            OnBoardingScreen(onFinished = {
                navHostController.navigate(Destination.Login.route)
            })
        }

        composable(route = Destination.Login.route) {
            LoginScreen (
                onLoginClick = {
                navHostController.navigate(Destination.Registration.route)
            },
                onRegistrationClick = {
                    navHostController.navigate(Destination.Registration.route)
                },
                onForgotPasswordClick = {
                    navHostController.navigate(Destination.ForgotPassword.route)
                }
            )
        }

        composable(route = Destination.Registration.route) {
            RegistrationScreen(onRegistrationCorrect = {
                navHostController.navigateUp()
                // @TODO
            },
                onLoginClick = {
                    navHostController.navigateUp()
                }
            )
        }

        composable(route = Destination.ForgotPassword.route) {
            ForgotPasswordScreen(onBackClick = {
                 navHostController.navigateUp()
             }, onResetPasswordClick = {

             })
        }
    }
}