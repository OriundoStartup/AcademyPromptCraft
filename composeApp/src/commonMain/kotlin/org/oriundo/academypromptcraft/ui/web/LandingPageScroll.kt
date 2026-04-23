package org.oriundo.academypromptcraft.ui.web

import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier

enum class SectionId { HERO, COURSES, METHODOLOGY, PRICING, CTA }

data class LandingScrollState(
    val scrollState: androidx.compose.foundation.ScrollState,
    val sectionOffsets: Map<SectionId, Float> = emptyMap(),
    val isDesktop: Boolean = true
)

@Composable
fun rememberLandingScrollState(): LandingScrollState {
    val scrollState = rememberScrollState()
    return remember(scrollState) {
        LandingScrollState(scrollState = scrollState, isDesktop = true)
    }
}

val LocalLandingScroll = staticCompositionLocalOf<LandingScrollState> {
    error("No LandingScrollState provided")
}