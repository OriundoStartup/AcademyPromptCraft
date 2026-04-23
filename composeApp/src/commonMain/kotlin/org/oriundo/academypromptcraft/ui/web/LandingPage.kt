package org.oriundo.academypromptcraft.ui.web

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.web.components.TopBarWeb
import org.oriundo.academypromptcraft.ui.web.sections.CoursesPreviewSection
import org.oriundo.academypromptcraft.ui.web.sections.CTASection
import org.oriundo.academypromptcraft.ui.web.sections.HeroSection
import org.oriundo.academypromptcraft.ui.web.sections.PricingSection
import org.oriundo.academypromptcraft.ui.web.sections.FooterSection
import org.oriundo.academypromptcraft.ui.web.sections.MethodologySection

@Composable
fun LandingPage() {
    val scrollState = rememberScrollState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.BackgroundDark)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopBarWeb()
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
            ) {
                HeroSection()
                CoursesPreviewSection()
                MethodologySection()
                PricingSection()
                CTASection()
                FooterSection()
            }
        }
    }
}