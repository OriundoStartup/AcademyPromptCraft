package org.oriundo.academypromptcraft.ui.web.sections

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.theme.AppTheme

@Composable
fun MethodologySection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.SurfaceDark)
            .padding(vertical = 80.dp, horizontal = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(48.dp)
    ) {
        // Title with gradient brush
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "El método PromptCraft",
                style = MaterialTheme.typography.headlineLarge.copy(
                    brush = Brush.linearGradient(
                        colors = listOf(AppColors.PrimaryViolet, AppColors.AccentIndigo)
                    )
                )
            )
            Text(
                text = "Una metodología probada para construir con IA",
                color = AppColors.TextSecondary,
                fontSize = 16.sp
            )
        }

        // Horizontal stepper
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StepItem(number = "1", title = "Prompt Engineering", description = "Diseña antes de codear")
            
            DashedConnector()
            
            StepItem(number = "2", title = "Arquitectura", description = "MVC + Clean en KMP")
            
            DashedConnector()
            
            StepItem(number = "3", title = "Construcción", description = "Compose Multiplatform")
            
            DashedConnector()
            
            StepItem(number = "4", title = "Producción", description = "Deploy en 3 plataformas")
        }
    }
}

@Composable
private fun StepItem(
    number: String,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(120.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Circle with border
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(40.dp)
                .background(
                    AppColors.PrimaryPurple.copy(alpha = 0.15f),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = AppColors.PrimaryViolet,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Title
        Text(
            text = title,
            color = AppColors.TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )

        // Description
        Text(
            text = description,
            color = AppColors.TextSecondary,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(120.dp)
        )
    }
}

@Composable
private fun DashedConnector() {
    Canvas(
        modifier = Modifier
            .width(40.dp)
            .height(2.dp)
    ) {
        drawLine(
            color = AppColors.BorderCard,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
        )
    }
}