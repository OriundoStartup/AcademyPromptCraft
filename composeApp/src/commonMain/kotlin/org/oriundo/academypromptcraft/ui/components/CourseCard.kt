package org.oriundo.academypromptcraft.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.CourseRoute
import org.oriundo.academypromptcraft.domain.model.Level
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.theme.AppTheme

@Composable
fun CourseCard(
    course: Course,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val routeGradient = when (course.route) {
        CourseRoute.FOUNDATIONS -> listOf(AppColors.PrimaryPurple, AppColors.AccentIndigo)
        CourseRoute.DEVELOPMENT -> listOf(Color(0xFF0F766E), Color(0xFF0D9488))
        CourseRoute.PRODUCTION -> listOf(Color(0xFF9333EA), Color(0xFF7C3AED))
    }

    Column(
        modifier = modifier
            .width(260.dp)
            .height(200.dp)
    ) {
        // Top area with gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Brush.horizontalGradient(colors = routeGradient),
                    RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                // Level badge top-right
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Text(
                        text = course.level.name.lowercase().replaceFirstChar { it.uppercase() },
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Course title bottom-left
                Text(
                    text = course.title,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Bottom area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.SurfaceCard, RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = course.description,
                color = AppColors.TextSecondary,
                fontSize = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Duration chip
                Text(
                    text = "${course.durationMinutes / 60}h",
                    color = AppColors.TextSecondary,
                    fontSize = 11.sp
                )

                // CTA button
                Text(
                    text = "Ver curso →",
                    color = AppColors.PrimaryViolet,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}