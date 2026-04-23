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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.LocalNavController
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun PricingSection() {
    val navController = LocalNavController.current
    var isLifetime by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.SurfaceDark)
            .padding(vertical = 80.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "PRECIOS",
                color = AppColors.PrimaryViolet,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "Invierte una vez, construye para siempre.",
                color = AppColors.TextPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Sin suscripciones ocultas. Todo incluido.",
                color = AppColors.TextSecondary,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }

        Row(
            modifier = Modifier
                .background(AppColors.SurfaceCard, RoundedCornerShape(24.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .clickable { isLifetime = false }
                    .background(
                        if (!isLifetime) AppColors.PrimaryPurple else AppColors.SurfaceCard,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Mensual",
                    color = if (!isLifetime) AppColors.TextPrimary else AppColors.TextSecondary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Box(
                modifier = Modifier
                    .clickable { isLifetime = true }
                    .background(
                        if (isLifetime) AppColors.PrimaryPurple else AppColors.SurfaceCard,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "De por vida",
                    color = if (isLifetime) AppColors.TextPrimary else AppColors.TextSecondary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlanCard(
                planName = "Explorador",
                price = "Gratis",
                billingNote = "siempre gratis",
                features = listOf("Módulos 1 y 2 completos", "Prompt Engineering nivel 1", "Comunidad básica", "Sin proyecto guiado"),
                ctaText = "Empezar gratis",
                isPopular = false,
                onClick = { navController.navigate(AppDestinations.Register) }
            )

            PlanCard(
                planName = "Builder",
                price = if (isLifetime) "$299" else "$29",
                billingNote = if (isLifetime) "acceso de por vida" else "/mes facturado mensual",
                features = listOf("15 módulos completos", "Proyecto guiado personalizado", "Prompt Studio con 12 templates", "Certificación al finalizar", "Comunidad + mentorías grupales", "Actualizaciones incluidas"),
                ctaText = "Empezar ahora →",
                isPopular = true,
                onClick = { navController.navigate(AppDestinations.Register) }
            )

            PlanCard(
                planName = "Equipo",
                price = "$99",
                billingNote = "/mes mínimo 5 personas",
                features = listOf("Todo de Builder × equipo", "Dashboard de progreso del equipo", "Sesiones de revisión de código", "Proyecto de equipo guiado", "Factura empresarial"),
                ctaText = "Contactar",
                isPopular = false,
                onClick = { }
            )
        }
    }
}

@Composable
private fun PlanCard(
    planName: String,
    price: String,
    billingNote: String,
    features: List<String>,
    ctaText: String,
    isPopular: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(16.dp),
        border = if (isPopular) BorderStroke(1.5.dp, AppColors.PrimaryPurple) else BorderStroke(1.dp, AppColors.BorderCard)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp)
        ) {
            Text(text = planName, color = AppColors.TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(text = price, color = AppColors.TextPrimary, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text(text = billingNote, color = AppColors.TextSecondary, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp, start = 4.dp))
            }
            Spacer(Modifier.height(16.dp))
            features.forEach { feature ->
                Row(modifier = Modifier.padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("✓", color = AppColors.PrimaryViolet, fontSize = 12.sp)
                    Text(text = feature, color = AppColors.TextSecondary, fontSize = 14.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            if (isPopular) {
                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = ctaText, color = AppColors.TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            } else {
                OutlinedButton(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    border = BorderStroke(1.dp, AppColors.BorderCard),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = ctaText, color = AppColors.TextSecondary, fontSize = 14.sp)
                }
            }
        }
    }
}