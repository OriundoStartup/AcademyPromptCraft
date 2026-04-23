package org.oriundo.academypromptcraft.ui.web.sections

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.BackgroundDark)
            .padding(vertical = 48.dp, horizontal = 40.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(AppColors.PrimaryPurple, AppColors.AccentIndigo)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "A", color = AppColors.TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(text = "PromptCraft Academy", color = AppColors.PrimaryViolet, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                }
                Text(
                    text = "Construye con IA. Lanza con confianza.",
                    color = AppColors.TextSecondary,
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    SocialButton("in")
                    SocialButton("gh")
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Producto", color = AppColors.TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                FooterLink("Cursos")
                FooterLink("Prompt Studio")
                FooterLink("Precios")
                FooterLink("Comunidad")
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Recursos", color = AppColors.TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                FooterLink("Documentación KMP")
                FooterLink("Blog")
                FooterLink("Changelog")
                FooterLink("Soporte")
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Legal", color = AppColors.TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                FooterLink("Términos de uso")
                FooterLink("Política de privacidad")
                FooterLink("Política de cookies")
            }
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "© 2025 PromptCraft Academy. Todos los derechos reservados.",
                color = AppColors.TextSecondary,
                fontSize = 12.sp
            )
            Text(text = "Hecho con Kotlin ❤️", color = AppColors.TextSecondary, fontSize = 12.sp)
        }
    }
}

@Composable
private fun SocialButton(label: String) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(AppColors.SurfaceCard),
        contentAlignment = Alignment.Center
    ) {
        Text(text = label, color = AppColors.TextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun FooterLink(text: String) {
    Text(
        text = text,
        color = AppColors.TextSecondary,
        fontSize = 13.sp,
        modifier = Modifier.padding(vertical = 4.dp).clickable { }
    )
}