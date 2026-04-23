package org.oriundo.academypromptcraft.ui.sdlc.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.sdlc.ChallengeConsequence
import org.oriundo.academypromptcraft.domain.model.sdlc.ConsequenceType
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun ConsequenceCard(
    consequence: ChallengeConsequence,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val typeColor = when (consequence.type) {
        ConsequenceType.SUCCESS -> AppColors.AccentGreen
        ConsequenceType.WARNING -> AppColors.AccentAmber
        ConsequenceType.CRITICAL_FAIL -> AppColors.ErrorRed
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(typeColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = when (consequence.type) {
                            ConsequenceType.SUCCESS -> "✓"
                            ConsequenceType.WARNING -> "⚠"
                            ConsequenceType.CRITICAL_FAIL -> "✗"
                        },
                        color = typeColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column {
                    Text(
                        text = consequence.title,
                        color = AppColors.TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = when (consequence.type) {
                            ConsequenceType.SUCCESS -> "¡Éxito!"
                            ConsequenceType.WARNING -> "Advertencia"
                            ConsequenceType.CRITICAL_FAIL -> "Fallo crítico"
                        },
                        color = typeColor,
                        fontSize = 12.sp
                    )
                }
            }

            Text(
                text = consequence.description,
                color = AppColors.TextSecondary,
                fontSize = 14.sp
            )

            if (consequence.projectHealthDelta != 0) {
                Text(
                    text = "Salud del proyecto: ${if (consequence.projectHealthDelta > 0) "+" else ""}${consequence.projectHealthDelta}%",
                    color = when {
                        consequence.projectHealthDelta > 0 -> AppColors.AccentGreen
                        else -> AppColors.ErrorRed
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(
                text = consequence.learnNote,
                color = AppColors.TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.PrimaryPurple
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Continuar", color = Color.White)
            }
        }
    }
}