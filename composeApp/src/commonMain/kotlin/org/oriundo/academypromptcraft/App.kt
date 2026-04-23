package org.oriundo.academypromptcraft

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.oriundo.academypromptcraft.navigation.AppNavHost
import org.oriundo.academypromptcraft.navigation.NavigationController
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.theme.AppTheme

@Composable
fun App() {
    val navController = NavigationController()
    
    AppTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.BackgroundDark)
        ) {
            AppNavHost(navController = navController)
        }
    }
}