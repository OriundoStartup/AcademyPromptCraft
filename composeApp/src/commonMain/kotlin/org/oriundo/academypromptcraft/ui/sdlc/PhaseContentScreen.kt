package org.oriundo.academypromptcraft.ui.sdlc

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.data.fake.sdlc.SdlcLearningContent
import org.oriundo.academypromptcraft.domain.model.sdlc.BestPractice
import org.oriundo.academypromptcraft.domain.model.sdlc.CommonMistake
import org.oriundo.academypromptcraft.domain.model.sdlc.KeyConcept
import org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhaseId
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.NavigationController
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun PhaseContentScreen(
    phaseId: String,
    navController: NavigationController,
    modifier: Modifier = Modifier
) {
    val parsedId = phaseId.let {
        try { SdlcPhaseId.valueOf(phaseId) } catch (e: Exception) { null }
    }

    if (parsedId == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Fase no encontrada", color = AppColors.TextSecondary)
        }
        return
    }

    val content = SdlcLearningContent.PHASE_CONTENTS[parsedId]
    if (content == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Contenido no disponible", color = AppColors.TextSecondary)
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.BackgroundDark)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        HeaderSection(
            title = content.title,
            subtitle = content.subtitle,
            description = content.description,
            color = Color(phaseColor(parsedId))
        )

        ObjectivesSection(objectives = content.learningObjectives)

        KeyConceptsSection(concepts = content.keyConcepts)

        BestPracticesSection(practices = content.bestPractices, accentColor = Color(phaseColor(parsedId)))

        CommonMistakesSection(mistakes = content.commonMistakes)

        TipsSection(tips = content.tips)

        ActionButtons(
            onStartChallenge = {
                val dest = when (parsedId) {
                    SdlcPhaseId.REQUIREMENTS -> AppDestinations.SdlcRequirements
                    SdlcPhaseId.DESIGN -> AppDestinations.SdlcDesign
                    SdlcPhaseId.IMPLEMENTATION -> AppDestinations.SdlcImplementation
                    SdlcPhaseId.TESTING -> AppDestinations.SdlcTesting
                    SdlcPhaseId.DEPLOYMENT -> AppDestinations.SdlcDeployment
                    SdlcPhaseId.MAINTENANCE -> AppDestinations.SdlcMaintenance
                    SdlcPhaseId.RETROSPECTIVE -> AppDestinations.SdlcRetrospective
                }
                navController.navigate(dest)
            },
            onBack = { navController.navigateBack() }
        )
    }
}

private fun phaseColor(phaseId: SdlcPhaseId): Long {
    return when (phaseId) {
        SdlcPhaseId.REQUIREMENTS -> 0xFF6366F1
        SdlcPhaseId.DESIGN -> 0xFFEC4899
        SdlcPhaseId.IMPLEMENTATION -> 0xFF10B981
        SdlcPhaseId.TESTING -> 0xFFF59E0B
        SdlcPhaseId.DEPLOYMENT -> 0xFF3B82F6
        SdlcPhaseId.MAINTENANCE -> 0xFF8B5CF6
        SdlcPhaseId.RETROSPECTIVE -> 0xFF14B8A6
    }
}

@Composable
private fun HeaderSection(
    title: String,
    subtitle: String,
    description: String,
    color: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "← Volver",
                color = AppColors.PrimaryViolet,
                fontSize = 14.sp,
                modifier = Modifier.clickable { }
            )
        }

        Text(
            text = title,
            color = color,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = subtitle,
            color = AppColors.TextSecondary,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            color = AppColors.TextPrimary,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    }
}

@Composable
private fun ObjectivesSection(objectives: List<String>) {
    SectionCard(title = "🎯 Objetivos de Aprendizaje") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            objectives.forEach { objective ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "✓",
                        color = AppColors.SuccessGreen,
                        fontSize = 14.sp
                    )
                    Text(
                        text = objective,
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun KeyConceptsSection(concepts: List<KeyConcept>) {
    SectionCard(title = "📚 Conceptos Clave") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            concepts.forEach { concept ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = concept.title,
                        color = AppColors.PrimaryViolet,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = concept.description,
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp
                    )
                    concept.example?.let { example ->
                        Text(
                            text = "Ejemplo: $example",
                            color = AppColors.TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BestPracticesSection(practices: List<BestPractice>, accentColor: Color) {
    SectionCard(title = "⭐ Mejores Prácticas") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            practices.forEach { practice ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = practice.title,
                        color = accentColor,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = practice.description,
                        color = AppColors.TextPrimary,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "→ ${practice.whyItMatters}",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun CommonMistakesSection(mistakes: List<CommonMistake>) {
    SectionCard(title = "⚠️ Errores Comunes", isWarning = true) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            mistakes.forEach { mistake ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "✗ ${mistake.mistake}",
                        color = AppColors.ErrorRed,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "✓ ${mistake.correctApproach}",
                        color = AppColors.SuccessGreen,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "Consecuencia: ${mistake.consequences}",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun TipsSection(tips: List<String>) {
    SectionCard(title = "💡 Tips Pro") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            tips.forEach { tip ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "•",
                        color = AppColors.AccentAmber,
                        fontSize = 14.sp
                    )
                    Text(
                        text = tip,
                        color = AppColors.TextPrimary,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    isWarning: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(AppColors.SurfaceCard)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            color = if (isWarning) AppColors.AccentAmber else AppColors.TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        content()
    }
}

@Composable
private fun ActionButtons(
    onStartChallenge: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        androidx.compose.material3.Button(
            onClick = onStartChallenge,
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = AppColors.PrimaryViolet
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Iniciar Desafíos →",
                color = AppColors.TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        androidx.compose.material3.OutlinedButton(
            onClick = onBack,
            colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                contentColor = AppColors.TextSecondary
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(
                text = "Volver",
                color = AppColors.TextSecondary
            )
        }
    }
}