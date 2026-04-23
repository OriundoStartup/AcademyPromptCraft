package org.oriundo.academypromptcraft.ui.web.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.LocalNavController
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun TopBarWeb() {
    val navController = LocalNavController.current
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.BackgroundDark)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 40.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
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
                    Text(
                        text = "A",
                        color = AppColors.TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
Text(
                    text = "PromptCraft Academy",
                    color = AppColors.PrimaryViolet,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
            
            Row(
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.navigate(AppDestinations.Login) },
                    modifier = Modifier.height(36.dp),
                    border = BorderStroke(1.dp, AppColors.BorderCard),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Iniciar sesión", fontSize = 13.sp, color = AppColors.TextSecondary)
                }
                Button(
                    onClick = { navController.navigate(AppDestinations.Register) },
                    modifier = Modifier.height(36.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple)
                ) {
                    Text("Únete gratis →", fontSize = 13.sp, color = AppColors.TextPrimary)
                }
            }
        }
        
        HorizontalDivider(
            color = AppColors.BorderSubtle,
            thickness = 0.5.dp,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}