package org.oriundo.academypromptcraft.ui.web.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.ui.theme.AppColors
import org.oriundo.academypromptcraft.ui.theme.AppTheme

@Composable
fun ProblemSection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 80.dp, horizontal = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(40.dp)
    ) {
        // Section label + title
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "EL PROBLEMA",
                color = AppColors.PrimaryViolet,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "¿Por qué fallan los proyectos de software?",
                color = AppColors.TextPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Row of 3 ProblemCards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterHorizontally)
        ) {
            ProblemCard(
                icon = "📉",
                title = "Sin metodología",
                description = "Aprenden piezas sueltas sin entender cómo encajan en un proyecto real."
            )
            ProblemCard(
                icon = "🤷",
                title = "Prompts sin control",
                description = "Usan la IA como caja negra y no saben qué pedir ni por qué."
            )
            ProblemCard(
                icon = "🏗️",
                title = "Sin arquitectura",
                description = "Escriben código sin estructura y el proyecto colapsa antes de terminar."
            )
        }
    }
}

@Composable
private fun ProblemCard(
    icon: String,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(280.dp)
            .background(AppColors.SurfaceCard, RoundedCornerShape(12.dp))
            .border(1.dp, AppColors.BorderCard, RoundedCornerShape(12.dp))
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Icon
        Box(
            modifier = Modifier
                .background(
                    AppColors.PrimaryPurple.copy(alpha = 0.15f),
                    RoundedCornerShape(8.dp)
                )
                .padding(8.dp)
        ) {
            Text(
                text = icon,
                fontSize = 20.sp
            )
        }

        // Title
        Text(
            text = title,
            color = AppColors.TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )

        // Description
        Text(
            text = description,
            color = AppColors.TextSecondary,
            fontSize = 14.sp,
            lineHeight = 22.sp
        )
    }
}