package kz.stierlitz.cinecircle.features.auth.presentation.forgotPassword

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

@Composable
fun ForgotPasswordScreen(
    onBackClick: () -> Unit,
    onResetPasswordClick: () -> Unit,
) {
    Box(contentAlignment = Alignment.Center) {
        Text("Forgot Password Screen")
    }
}