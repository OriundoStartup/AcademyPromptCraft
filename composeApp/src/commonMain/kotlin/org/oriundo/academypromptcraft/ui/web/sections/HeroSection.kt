package org.oriundo.academypromptcraft.ui.web.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.LocalNavController
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun HeroSection() {
    val navController = LocalNavController.current

    Box(modifier = Modifier.fillMaxWidth().background(AppColors.BackgroundDark)) {
        Box(
            modifier = Modifier.fillMaxWidth().height(500.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Box(
                modifier = Modifier.width(700.dp).height(500.dp).background(
                    Brush.radialGradient(
                        colors = listOf(
                            AppColors.PrimaryPurple.copy(alpha = 0.12f),
                            Color.Transparent
                        )
                    )
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 80.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Eyebrow badge
            Row(
                modifier = Modifier
                    .background(
                        AppColors.SurfaceCard,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(6.dp)
                        .height(6.dp)
                        .background(AppColors.PrimaryPurple, RoundedCornerShape(3.dp))
                )
                Text(
                    text = "Plataforma KMP + IA",
                    color = AppColors.PrimaryViolet,
                    fontSize = 11.sp
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Aprende a construir con IA",
                    color = AppColors.TextPrimary,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "como un dev profesional.",
                    color = AppColors.PrimaryViolet,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Text(
                text = "De la idea al producto en producción.\nAndroid, iOS y Web desde un solo proyecto Kotlin.",
                color = AppColors.TextSecondary,
                fontSize = 17.sp,
                lineHeight = 28.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("★", color = AppColors.PrimaryViolet, fontSize = 14.sp)
                    Text("200+ estudiantes", color = AppColors.TextSecondary, fontSize = 13.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("✓", color = AppColors.PrimaryViolet, fontSize = 14.sp)
                    Text("15 módulos", color = AppColors.TextSecondary, fontSize = 13.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("⚡", color = AppColors.PrimaryViolet, fontSize = 14.sp)
                    Text("3 plataformas", color = AppColors.TextSecondary, fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(32.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { navController.navigate(AppDestinations.Register) },
                    modifier = Modifier.height(52.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 36.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(AppColors.PrimaryPurple, AppColors.AccentIndigo)
                                ),
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Empezar gratis →",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                OutlinedButton(
                    onClick = { navController.navigate(AppDestinations.Dashboard) },
                    modifier = Modifier.height(52.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AppColors.BorderCard)
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Ver el programa",
                            color = AppColors.TextSecondary,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Sin tarjeta de crédito · Acceso inmediato · Cancela cuando quieras",
                color = AppColors.TextSecondary,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}