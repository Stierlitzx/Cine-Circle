package kz.stierlitz.cinecircle.features.auth.presentation.registration

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle.Companion.Italic
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kz.stierlitz.cinecircle.R
import kz.stierlitz.cinecircle.features.auth.presentation.components.AuthButton
import kz.stierlitz.cinecircle.features.auth.presentation.components.AuthTextField
import kz.stierlitz.cinecircle.theme.Graphik
import kz.stierlitz.cinecircle.theme.SpaceGrotesk

@Composable
fun RegistrationScreen(
    onRegistrationCorrect: () -> Unit,
    onLoginClick: () -> Unit,
    viewModel: RegistrationViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val scrollState = rememberScrollState()

    val keyboardHeight = WindowInsets.ime.getBottom(LocalDensity.current)

    val focusManager = LocalFocusManager.current
    val focusRequester = remember {
        FocusRequester()
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is RegistrationEffect.NavigateToHome -> onRegistrationCorrect // @TO DO
                is RegistrationEffect.NavigateToLogin -> onLoginClick
            }
        }
    }

    LaunchedEffect(key1 = keyboardHeight) {
        scrollState.scrollBy(keyboardHeight.toFloat())
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        focusManager.clearFocus()
                    })
                },
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.align(Alignment.CenterHorizontally).size(100.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "CineSocial",
                fontFamily = SpaceGrotesk,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 40.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Movies are better watched together",
                fontFamily = Graphik,
                fontWeight = FontWeight.Bold,
                fontStyle = Italic,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(48.dp))
            Text(
                text = "Create your account",
                fontFamily = SpaceGrotesk,
                fontWeight = FontWeight.Medium,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Track what you watch. Share it with people who care.",
                fontFamily = SpaceGrotesk,
                fontWeight = FontWeight.Medium,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.tertiary,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(32.dp))

            AuthTextField(
                name = "Email",
                value = state.email,
                focusManager = focusManager,
                focusRequester = focusRequester,
                placeholder = "name@example.com",
                onValueChange = { viewModel.onIntent(RegistrationIntent.EmailChanged(it)) },
            )
            Spacer(Modifier.height(20.dp))
            AuthTextField(
                name = "Username",
                value = state.username,
                focusManager = focusManager,
                focusRequester = focusRequester,
                placeholder = "cine_user_1488",
                onValueChange = { viewModel.onIntent(RegistrationIntent.UsernameChanged(it)) },
            )
            Spacer(Modifier.height(20.dp))
            AuthTextField(
                name = "Password",
                value = state.password,
                placeholder = "••••••••",
                focusManager = focusManager,
                focusRequester = focusRequester,
                isPassword = true,
                onValueChange = { viewModel.onIntent(RegistrationIntent.PasswordChanged(it)) },
            )
            Spacer(Modifier.height(20.dp))
            AuthTextField(
                name = "Confirm Password",
                value = state.confirmPassword,
                placeholder = "••••••••",
                focusManager = focusManager,
                focusRequester = focusRequester,
                isPassword = true,
                onValueChange = { viewModel.onIntent(RegistrationIntent.ConfirmPasswordChanged(it)) },
            )

            Spacer(Modifier.height(36.dp))
            AuthButton(
                text = "Create account",
                onClick = onLoginClick, // @TODO
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Already have an account?",
                    fontFamily = SpaceGrotesk,
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.tertiary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }) {
                        //@TODO
                    }
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "Sign up",
                    fontFamily = SpaceGrotesk,
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }) {
                        onLoginClick
                    }
                )
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}