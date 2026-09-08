package kz.stierlitz.cinecircle.features.auth.presentation.onBoarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle.Companion.Italic
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kz.stierlitz.cinecircle.R
import kz.stierlitz.cinecircle.features.auth.presentation.components.GlassButton
import kz.stierlitz.cinecircle.features.auth.presentation.components.PrimaryButton
import kz.stierlitz.cinecircle.theme.BackgroundColor
import kz.stierlitz.cinecircle.theme.Graphik

@Composable
fun OnBoardingScreen(
    onFinished: () -> Unit,
    viewModel: OnBoardingViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val pagerState = rememberPagerState(pageCount = { state.pageCount })

    LaunchedEffect(state.currentPage) {
        if (pagerState.currentPage != state.currentPage) {
            pagerState.animateScrollToPage(state.currentPage)
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        if (pagerState.currentPage != state.currentPage) {
            viewModel.onIntent(OnBoardingIntent.PageChanged(pagerState.currentPage))
        }
    }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is OnBoardingEffect.NavigateToAuth -> onFinished()
            }
        }
    }

    Scaffold(
        containerColor = BackgroundColor
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {

            // HorizontalPager drives swipe gesture + index only.
            // It has no visible content of its own — invisible drag surface.
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { /* empty page content — gesture surface only */ }

            // Actual visuals: crossfade image + shimmer text on top,
            // completely decoupled from pager's slide animation.
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    AnimatedContent(
                        targetState = pagerState.currentPage,
                        transitionSpec = {
                            fadeIn(animationSpec = tween(500)) togetherWith
                                    fadeOut(animationSpec = tween(500))
                        },
                        label = "onboarding_image"
                    ) { page ->
                        Image(
                            painter = painterResource(id = onBoardingPages[page].imageRes),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            alignment = Alignment.TopCenter,
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Logo + Skip stay fixed, unaffected by page change
                    Row(
                        Modifier.padding(top = 48.dp, start = 24.dp, end = 24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo),
                            contentDescription = "Logo",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "CineSocial",
                            fontFamily = Graphik,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.headlineMedium,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        GlassButton(
                            text = "Skip",
                            onClick = { viewModel.onIntent(OnBoardingIntent.SkipClicked) }
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, BackgroundColor)
                                )
                            )
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BackgroundColor)
                        .padding(
                            start = 24.dp,
                            end = 24.dp,
                            bottom = innerPadding.calculateBottomPadding()
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    AnimatedContent(
                        targetState = pagerState.currentPage,
                        transitionSpec = {
                            (fadeIn(animationSpec = tween(450)) +
                                    scaleIn(initialScale = 0.96f, animationSpec = tween(450))) togetherWith
                                    (fadeOut(animationSpec = tween(250)))
                        },
                        label = "onboarding_text"
                    ) { page ->
                        val data = onBoardingPages[page]
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = data.titleLine1,
                                fontFamily = Graphik,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.headlineMedium,
                                fontSize = 36.sp,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = data.titleLine2,
                                fontFamily = Graphik,
                                fontWeight = FontWeight.Bold,
                                fontStyle = Italic,
                                style = MaterialTheme.typography.headlineMedium,
                                fontSize = 36.sp,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(24.dp))
                            Text(
                                text = data.description,
                                fontFamily = Graphik,
                                fontWeight = FontWeight.Normal,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.headlineMedium,
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))
                    PageIndicator(
                        pageCount = state.pageCount,
                        currentPage = pagerState.currentPage
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                    PrimaryButton(
                        text = if (pagerState.currentPage == state.pageCount - 1) "Continue" else "Next",
                        onClick = { viewModel.onIntent(OnBoardingIntent.NextClicked) }
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun PageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    inactiveColor: Color = Color.White.copy(alpha = 0.3f)
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { index ->
            val isSelected = index == currentPage
            val width by animateDpAsState(
                targetValue = if (isSelected) 24.dp else 8.dp,
                label = "indicator_width"
            )
            val color by animateColorAsState(
                targetValue = if (isSelected) activeColor else inactiveColor,
                label = "indicator_color"
            )

            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(width)
                    .clip(RoundedCornerShape(50))
                    .background(color)
            )
        }
    }
}

data class OnBoardingPageData(
    val imageRes: Int,
    val titleLine1: String,
    val titleLine2: String,
    val description: String
)

val onBoardingPages = listOf(
    OnBoardingPageData(
        imageRes = R.drawable.darth_maul_7,
        titleLine1 = "Discover your next",
        titleLine2 = "obsession",
        description = "Browse millions of films, track your watchlist, and see what's trending globally."
    ),
    OnBoardingPageData(
        imageRes = R.drawable.darth_maul_1_up,
        titleLine1 = "Never lose track",
        titleLine2 = "again",
        description = "Build your watchlist, rate what you've seen, and pick up where you left off."
    ),
    OnBoardingPageData(
        imageRes = R.drawable.darth_maul_2,
        titleLine1 = "Better with",
        titleLine2 = "friends",
        description = "Drop your score, leave a note, and start the debate. Every movie is more fun watched together."
    ),
)