package org.oriundo.academypromptcraft.ui.web.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.LocalNavController
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun CoursesPreviewSection() {
    val navController = LocalNavController.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.BackgroundDark)
            .padding(vertical = 80.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "EL PROGRAMA",
                color = AppColors.PrimaryViolet,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "3 rutas. 15 módulos. Tu proyecto real.",
                color = AppColors.TextPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "De la idea al producto en producción",
                color = AppColors.TextSecondary,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RouteCard(
                emoji = "🧱",
                title = "Fundamentos",
                subtitle = "De la idea a tu primer feature funcionando en KMP.",
                modules = 5,
                duration = "~9h",
                isHighlighted = false,
                routeColor = AppColors.PrimaryPurple,
                onClick = { navController.navigate(AppDestinations.Dashboard) }
            )

            RouteCard(
                emoji = "⚡",
                title = "Desarrollo real",
                subtitle = "Networking, base de datos, UI avanzada y testing profesional.",
                modules = 5,
                duration = "~13h",
                isHighlighted = true,
                routeColor = AppColors.PrimaryViolet,
                onClick = { navController.navigate(AppDestinations.Dashboard) }
            )

            RouteCard(
                emoji = "🚀",
                title = "Producción",
                subtitle = "CI/CD, deploy, monitoreo y tu proyecto en los stores.",
                modules = 5,
                duration = "~10h",
                isHighlighted = false,
                routeColor = AppColors.AccentIndigo,
                onClick = { navController.navigate(AppDestinations.Dashboard) }
            )
        }
    }
}

@Composable
private fun RouteCard(
    emoji: String,
    title: String,
    subtitle: String,
    modules: Int,
    duration: String,
    isHighlighted: Boolean,
    routeColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(16.dp),
        border = if (isHighlighted) {
            BorderStroke(1.5.dp, AppColors.PrimaryPurple)
        } else {
            BorderStroke(1.dp, AppColors.BorderCard)
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .background(routeColor.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = emoji, fontSize = 20.sp)
                    }
                    Text(
                        text = title,
                        color = AppColors.TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                if (isHighlighted) {
                    Text(
                        text = "Más popular",
                        color = AppColors.PrimaryViolet,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .background(AppColors.PrimaryPurple.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = subtitle,
                color = AppColors.TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "$modules módulos",
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .background(AppColors.BorderCard, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
                Text(
                    text = duration,
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .background(AppColors.BorderCard, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Ver módulos →",
                color = AppColors.PrimaryViolet,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}