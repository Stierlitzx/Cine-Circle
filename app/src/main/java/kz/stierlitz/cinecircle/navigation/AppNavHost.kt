package kz.stierlitz.cinecircle.navigation

import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.coroutines.launch
import kz.stierlitz.cinecircle.features.auth.presentation.forgotPassword.ForgotPasswordScreen
import kz.stierlitz.cinecircle.features.auth.presentation.login.LoginScreen
import kz.stierlitz.cinecircle.features.auth.presentation.onBoarding.OnBoardingScreen
import kz.stierlitz.cinecircle.features.auth.presentation.registration.RegistrationScreen
import kz.stierlitz.cinecircle.features.movies.presentation.home.HomeScreen

@Composable
fun AppNavHost(
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = Destination.Login.route //OnBoarding.route
    ) {
        composable(route = Destination.OnBoarding.route) {
            OnBoardingScreen(onFinished = {
                navHostController.navigate(Destination.Login.route)
            })
        }

        composable(route = Destination.Login.route) {
            val snackbarHostState = remember { SnackbarHostState() }
            val scope = rememberCoroutineScope()

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                LoginScreen(
                    onLoginClick = {
                        navHostController.navigate(Destination.HomePage.route) {
                            popUpTo(0)
                        }
                    },
                    onRegistrationClick = {
                        navHostController.navigate(Destination.Registration.route)
                    },
                    onForgotPasswordClick = {
                        navHostController.navigate(Destination.ForgotPassword.route)
                    },
                    onShowError = { message ->
                        scope.launch {
                            snackbarHostState.showSnackbar(message)
                        }
                    }
                )
            }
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

        composable(route = Destination.HomePage.route) {
            HomeScreen(onBackClick = {
                navHostController.navigateUp()
            })
        }
    }
}