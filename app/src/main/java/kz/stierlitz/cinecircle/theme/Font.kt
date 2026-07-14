package kz.stierlitz.cinecircle.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import kz.stierlitz.cinecircle.R

val SpaceGrotesk = FontFamily (
    Font(R.font.space_grotesk_light, FontWeight.Light),
    Font(R.font.space_grotesk_regular, FontWeight.Normal),
    Font(R.font.space_grotesk_medium, FontWeight.Medium),
    Font(R.font.space_grotesk_semibold, FontWeight.SemiBold),
    Font(R.font.space_grotesk_bold, FontWeight.Bold),
)

val Graphik = FontFamily (
    Font(R.font.graphik_bold_trial, FontWeight.Bold),
    Font(R.font.graphik_regular_trial, FontWeight.Normal),
    Font(R.font.graphik_bold_italic_trial, FontWeight.Bold, FontStyle.Italic),
)