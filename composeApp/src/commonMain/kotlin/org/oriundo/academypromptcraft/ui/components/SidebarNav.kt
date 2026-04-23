package org.oriundo.academypromptcraft.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.User
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.theme.AppTheme

@Composable
fun SidebarNav(
    user: User?,
    currentRoute: String,
    onNavigate: (AppDestinations) -> Unit,
    modifier: Modifier = Modifier
) {
    val navItems = listOf(
        "Dashboard" to AppDestinations.Dashboard,
        "Mis cursos" to AppDestinations.MyCourses,
        "Prompt Studio" to AppDestinations.PromptStudio,
        "El Ciclo del Dev" to AppDestinations.SdlcSimulator,
        "Comunidad" to AppDestinations.Landing,
        "Configuración" to AppDestinations.Profile
    )

    Column(
        modifier = modifier
            .width(240.dp)
            .fillMaxHeight()
            .background(AppColors.SurfaceDark)
    ) {
        // Logo
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(AppColors.PrimaryPurple, CircleShape)
            )
            Text(
                text = "PromptCraft",
                color = AppColors.PrimaryViolet,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }

        // Nav items
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 16.dp)
        ) {
            navItems.forEach { (label, destination) ->
                val isActive = currentRoute == destination.route

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isActive) {
                                Modifier.background(
                                    AppColors.PrimaryPurple.copy(alpha = 0.1f),
                                    RoundedCornerShape(0.dp)
                                )
                            } else Modifier
                        )
                        .clickable { onNavigate(destination) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    if (isActive) {
                        Spacer(
                            modifier = Modifier
                                .width(2.dp)
                                .height(20.dp)
                                .background(AppColors.PrimaryPurple)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                    }

                    Text(
                        text = label,
                        color = if (isActive) AppColors.PrimaryViolet else AppColors.TextSecondary,
                        fontSize = 14.sp,
                        fontWeight = if (isActive) FontWeight.Medium else FontWeight.Normal
                    )
                }
            }
        }

        // User avatar section
        user?.let { currentUser ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Avatar circle with initials
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(AppColors.PrimaryPurple),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = currentUser.name.take(2).uppercase(),
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = currentUser.name,
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = currentUser.email,
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}