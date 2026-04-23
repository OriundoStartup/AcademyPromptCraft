package org.oriundo.academypromptcraft.ui.sdlc

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.sdlc.ChallengeType
import org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhaseId
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.NavigationController
import org.oriundo.academypromptcraft.ui.sdlc.components.ConsequenceCard
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun SdlcPhaseScreen(
    phaseId: String,
    viewModel: SdlcViewModel,
    navController: NavigationController,
    modifier: Modifier = Modifier
) {
    val state = viewModel.state

    LaunchedEffect(phaseId) {
        val parsedId = try {
            SdlcPhaseId.valueOf(phaseId)
        } catch (e: Exception) {
            null
        }
        parsedId?.let { viewModel.loadPhase(it) }
    }

    val currentPhase = state.currentPhase
    val currentChallenge = state.currentChallenge
    val isLoaded = currentPhase != null && currentChallenge != null

    if (!isLoaded) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (state.isLoading) {
                androidx.compose.material3.CircularProgressIndicator(
                    color = AppColors.PrimaryViolet
                )
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Fase no disponible",
                        color = AppColors.TextSecondary,
                        fontSize = 16.sp
                    )
                    androidx.compose.material3.TextButton(
                        onClick = { navController.navigateBack() }
                    ) {
                        Text("Volver", color = AppColors.PrimaryViolet)
                    }
                }
            }
        }
        return
    }

    state.phaseSummary?.let { summary ->
        PhaseSummaryScreen(
            summary = summary,
            onContinue = {
                viewModel.dismissSummary()
                navController.navigate(AppDestinations.SdlcSimulator)
            },
            onNextPhase = {
                val nextRoute = viewModel.goToNextPhase()
                if (nextRoute != null) {
                    val dest = AppDestinations.SdlcSimulator
                    val phaseDestination = when (nextRoute.uppercase()) {
                        "REQUIREMENTS" -> AppDestinations.SdlcRequirements
                        "DESIGN" -> AppDestinations.SdlcDesign
                        "IMPLEMENTATION" -> AppDestinations.SdlcImplementation
                        "TESTING" -> AppDestinations.SdlcTesting
                        "DEPLOYMENT" -> AppDestinations.SdlcDeployment
                        "MAINTENANCE" -> AppDestinations.SdlcMaintenance
                        "RETROSPECTIVE" -> AppDestinations.SdlcRetrospective
                        else -> AppDestinations.SdlcSimulator
                    }
                    navController.navigate(phaseDestination)
                } else {
                    navController.navigate(AppDestinations.SdlcSimulator)
                }
            }
        )
        return
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isCompactWidth = maxWidth < 600.dp

        if (isCompactWidth) {
            SdlcPhaseContentCompact(
                state = state,
                phase = currentPhase,
                challenge = currentChallenge,
                onBack = { navController.navigateBack() },
                onSelectOption = { optId -> viewModel.submitDecision(currentChallenge?.id ?: "", optId) },
                onDismissConsequence = { viewModel.dismissConsequence() },
                onContinue = { viewModel.completeChallenge() },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            SdlcPhaseContentDesktop(
                state = state,
                phase = currentPhase,
                challenge = currentChallenge,
                onBack = { navController.navigateBack() },
                onSelectOption = { optId -> viewModel.submitDecision(currentChallenge?.id ?: "", optId) },
                onDismissConsequence = { viewModel.dismissConsequence() },
                onContinue = { viewModel.completeChallenge() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun SdlcPhaseContentCompact(
    state: SdlcState,
    phase: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhase?,
    challenge: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcChallenge?,
    onBack: () -> Unit,
    onSelectOption: (String) -> Unit,
    onDismissConsequence: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.BackgroundDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "← Volver",
                color = AppColors.PrimaryViolet,
                fontSize = 14.sp,
                modifier = Modifier.clickable { onBack() }
            )
            if (phase != null) {
                Text(
                    text = phase.title,
                    color = AppColors.TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (phase == null || challenge == null) {
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = AppColors.PrimaryPurple)
            }
        } else {
            PhaseInfoCard(phase = phase)

            ChallengeCard(
                challenge = challenge,
                onSelectOption = onSelectOption,
                hasConsequence = state.showConsequence
            )

            if (state.showConsequence && state.lastConsequence != null) {
                ConsequenceCard(
                    consequence = state.lastConsequence!!,
                    onDismiss = {
                        onDismissConsequence()
                        onContinue()
                    }
                )
            }
        }
    }
}

@Composable
private fun SdlcPhaseContentDesktop(
    state: SdlcState,
    phase: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhase?,
    challenge: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcChallenge?,
    onBack: () -> Unit,
    onSelectOption: (String) -> Unit,
    onDismissConsequence: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(0.35f)
                .fillMaxSize()
                .background(AppColors.BackgroundDark)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "← Volver",
                color = AppColors.PrimaryViolet,
                fontSize = 14.sp,
                modifier = Modifier.clickable { onBack() }
            )

            if (phase != null) {
                PhaseInfoCard(phase = phase)

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Criterios de completion",
                        color = AppColors.TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    phase.completionCriteria.forEach { criteria ->
                        Text(
                            text = "• $criteria",
                            color = AppColors.TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(0.65f)
                .fillMaxSize()
                .background(AppColors.BackgroundDark)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            if (phase == null || challenge == null) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = AppColors.PrimaryPurple)
                }
            } else {
                Text(
                    text = "Desafío",
                    color = AppColors.TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                ChallengeCard(
                    challenge = challenge,
                    onSelectOption = onSelectOption,
                    hasConsequence = state.showConsequence
                )

                if (state.showConsequence && state.lastConsequence != null) {
                    ConsequenceCard(
                        consequence = state.lastConsequence!!,
                        onDismiss = {
                            onDismissConsequence()
                            onContinue()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun PhaseInfoCard(
    phase: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhase,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.fillMaxWidth()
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
                        .size(48.dp)
                        .background(Color(phase.accentColor), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = phase.icon,
                        fontSize = 24.sp
                    )
                }

                Column {
                    Text(
                        text = phase.title,
                        color = AppColors.TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = phase.subtitle,
                        color = AppColors.TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }

            Text(
                text = phase.description,
                color = AppColors.TextSecondary,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun ChallengeCard(
    challenge: org.oriundo.academypromptcraft.domain.model.sdlc.SdlcChallenge,
    onSelectOption: (String) -> Unit,
    hasConsequence: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedOption by remember { mutableStateOf<String?>(null) }

    Card(
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row {
                Text(
                    text = when (challenge.type) {
                        ChallengeType.DECISION -> "DECISION"
                        ChallengeType.PROMPT_WRITE -> "PROMPT"
                        ChallengeType.BUG_FIND -> "BUG HUNT"
                        ChallengeType.PRIORITIZE -> "PRIORITY"
                        ChallengeType.FILL_BLANK -> "FILL IN"
                        ChallengeType.REVIEW_CODE -> "CODE REVIEW"
                    },
                    color = Color(0xFF6366F1),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .background(
                            Color(0xFF6366F1).copy(alpha = 0.15f),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Text(
                text = challenge.title,
                color = AppColors.TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = challenge.scenario,
                color = AppColors.TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            if (challenge.type == ChallengeType.DECISION && !hasConsequence) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    challenge.options.forEach { option ->
                        OptionCard(
                            option = option,
                            isSelected = selectedOption == option.id,
                            onClick = {
                                selectedOption = option.id
                                onSelectOption(option.id)
                            }
                        )
                    }
                }
            }

            if (challenge.hint.isNotBlank()) {
                Text(
                    text = "💡 Pista: ${challenge.hint}",
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Recompensa:",
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp
                )
                Text(
                    text = "⚡ ${challenge.xpReward} XP",
                    color = AppColors.PrimaryViolet,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun OptionCard(
    option: org.oriundo.academypromptcraft.domain.model.sdlc.ChallengeOption,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        isSelected -> AppColors.PrimaryPurple
        else -> AppColors.BorderCard
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) AppColors.PrimaryPurple.copy(alpha = 0.1f) else AppColors.SurfaceCard
        ),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .background(
                        if (isSelected) AppColors.PrimaryPurple else AppColors.SurfaceCard,
                        RoundedCornerShape(4.dp)
                    )
                    .border(1.dp, borderColor, RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Text("✓", color = Color.White, fontSize = 12.sp)
                }
            }

            Text(
                text = option.text,
                color = AppColors.TextPrimary,
                fontSize = 14.sp
            )
        }
    }
}