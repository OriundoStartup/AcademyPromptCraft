package org.oriundo.academypromptcraft.ui.sdlc

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhase
import org.oriundo.academypromptcraft.domain.model.sdlc.SdlcPhaseId
import org.oriundo.academypromptcraft.domain.model.sdlc.SdlcProject
import org.oriundo.academypromptcraft.navigation.AppDestinations
import org.oriundo.academypromptcraft.navigation.NavigationController
import org.oriundo.academypromptcraft.ui.components.SidebarNav
import org.oriundo.academypromptcraft.ui.sdlc.components.ProjectHealthBar
import org.oriundo.academypromptcraft.ui.theme.AppColors

val LocalSdlcNavigator = staticCompositionLocalOf<NavigationController> { error("No nav controller") }

private enum class NodeStatus { LOCKED, AVAILABLE, COMPLETED }

@Composable
fun SdlcSimulatorScreen(
    navController: NavigationController,
    viewModel: SdlcViewModel,
    modifier: Modifier = Modifier
) {
    val state = viewModel.state
    val user = org.oriundo.academypromptcraft.data.fake.FakeDataSource.currentUser

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isDesktop = maxWidth >= 600.dp

        if (isDesktop) {
            Row(modifier = Modifier.fillMaxSize()) {
                SidebarNav(
                    user = user,
                    currentRoute = "sdlc_simulator",
                    onNavigate = { d -> navController.navigate(d) },
                    modifier = Modifier.width(240.dp)
                )
SdlcSimulatorContent(
                    project = state.project,
                    health = state.projectHealth,
                    xp = state.totalXp,
                    navigateToPhase = { phaseId ->
                        when (phaseId) {
                            SdlcPhaseId.REQUIREMENTS -> navController.navigate(AppDestinations.SdlcRequirements)
                            SdlcPhaseId.DESIGN -> navController.navigate(AppDestinations.SdlcDesign)
                            SdlcPhaseId.IMPLEMENTATION -> navController.navigate(AppDestinations.SdlcImplementation)
                            SdlcPhaseId.TESTING -> navController.navigate(AppDestinations.SdlcTesting)
                            SdlcPhaseId.DEPLOYMENT -> navController.navigate(AppDestinations.SdlcDeployment)
                            SdlcPhaseId.MAINTENANCE -> navController.navigate(AppDestinations.SdlcMaintenance)
                            SdlcPhaseId.RETROSPECTIVE -> navController.navigate(AppDestinations.SdlcRetrospective)
                            else -> {}
                        }
                    },
                    navigateToLearn = { phaseId ->
                        when (phaseId) {
                            SdlcPhaseId.REQUIREMENTS -> navController.navigate(AppDestinations.SdlcLearnRequirements)
                            SdlcPhaseId.DESIGN -> navController.navigate(AppDestinations.SdlcLearnDesign)
                            SdlcPhaseId.IMPLEMENTATION -> navController.navigate(AppDestinations.SdlcLearnImplementation)
                            SdlcPhaseId.TESTING -> navController.navigate(AppDestinations.SdlcLearnTesting)
                            SdlcPhaseId.DEPLOYMENT -> navController.navigate(AppDestinations.SdlcLearnDeployment)
                            SdlcPhaseId.MAINTENANCE -> navController.navigate(AppDestinations.SdlcLearnMaintenance)
                            SdlcPhaseId.RETROSPECTIVE -> navController.navigate(AppDestinations.SdlcLearnRetrospective)
                            else -> {}
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            SdlcSimulatorContent(
                project = state.project,
                health = state.projectHealth,
                xp = state.totalXp,
                navigateToPhase = { phaseId ->
                    when (phaseId) {
                        SdlcPhaseId.REQUIREMENTS -> navController.navigate(AppDestinations.SdlcRequirements)
                        SdlcPhaseId.DESIGN -> navController.navigate(AppDestinations.SdlcDesign)
                        SdlcPhaseId.IMPLEMENTATION -> navController.navigate(AppDestinations.SdlcImplementation)
                        SdlcPhaseId.TESTING -> navController.navigate(AppDestinations.SdlcTesting)
                        SdlcPhaseId.DEPLOYMENT -> navController.navigate(AppDestinations.SdlcDeployment)
                        SdlcPhaseId.MAINTENANCE -> navController.navigate(AppDestinations.SdlcMaintenance)
                        SdlcPhaseId.RETROSPECTIVE -> navController.navigate(AppDestinations.SdlcRetrospective)
                        else -> {}
                    }
                },
                navigateToLearn = { phaseId ->
                    when (phaseId) {
                        SdlcPhaseId.REQUIREMENTS -> navController.navigate(AppDestinations.SdlcLearnRequirements)
                        SdlcPhaseId.DESIGN -> navController.navigate(AppDestinations.SdlcLearnDesign)
                        SdlcPhaseId.IMPLEMENTATION -> navController.navigate(AppDestinations.SdlcLearnImplementation)
                        SdlcPhaseId.TESTING -> navController.navigate(AppDestinations.SdlcLearnTesting)
                        SdlcPhaseId.DEPLOYMENT -> navController.navigate(AppDestinations.SdlcLearnDeployment)
                        SdlcPhaseId.MAINTENANCE -> navController.navigate(AppDestinations.SdlcLearnMaintenance)
                        SdlcPhaseId.RETROSPECTIVE -> navController.navigate(AppDestinations.SdlcLearnRetrospective)
                        else -> {}
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun SdlcSimulatorContent(
    project: SdlcProject,
    health: Int,
    xp: Int,
    navigateToPhase: (SdlcPhaseId) -> Unit,
    navigateToLearn: (SdlcPhaseId) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.BackgroundDark)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("El Ciclo del Dev", color = AppColors.TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)

        ProjectHealthBar(projectName = project.name, industry = project.industry, health = health, totalXp = xp)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Fases", color = AppColors.TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Text(
                text = "7 fases • 21 desafíos",
                color = AppColors.TextSecondary,
                fontSize = 12.sp
            )
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(project.phases) { phase ->
                PhaseNodeCard(
                    phase = phase,
                    onLearn = { navigateToLearn(phase.id) },
                    onChallenge = { navigateToPhase(phase.id) }
                )
            }
        }

        StatsRow(currentPhase = project.currentPhaseIndex + 1, total = project.phases.size, health = health)
    }
}

@Composable
private fun PhaseNodeCard(
    phase: SdlcPhase,
    onLearn: () -> Unit,
    onChallenge: () -> Unit
) {
    val status = when {
        phase.isCompleted -> NodeStatus.COMPLETED
        phase.isUnlocked -> NodeStatus.AVAILABLE
        else -> NodeStatus.LOCKED
    }
    val color = Color(phase.accentColor)
    val isLocked = status == NodeStatus.LOCKED

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = when (status) {
                    NodeStatus.COMPLETED -> AppColors.AccentGreen
                    NodeStatus.AVAILABLE -> color
                    NodeStatus.LOCKED -> AppColors.SurfaceCard.copy(alpha = 0.5f)
                }
            ),
            shape = CircleShape,
            border = when (status) {
                NodeStatus.AVAILABLE -> BorderStroke(2.dp, color)
                NodeStatus.LOCKED -> BorderStroke(1.dp, AppColors.BorderSubtle)
                else -> null
            },
            modifier = Modifier.size(64.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = when (status) {
                        NodeStatus.COMPLETED -> "✓"
                        NodeStatus.AVAILABLE -> phase.icon
                        NodeStatus.LOCKED -> "🔒"
                    },
                    color = if (status == NodeStatus.LOCKED) AppColors.TextSecondary else Color.White,
                    fontSize = 24.sp
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = phase.title,
            color = AppColors.TextPrimary,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            maxLines = 2,
            modifier = Modifier.clickable { if (!isLocked) onChallenge() }
        )

        if (!isLocked) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = AppColors.PrimaryPurple.copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable(enabled = !isLocked) { onLearn() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📖", fontSize = 14.sp)
                    }
                }
                Card(
                    colors = CardDefaults.cardColors(containerColor = AppColors.PrimaryPurple.copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable(enabled = !isLocked) { onChallenge() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎯", fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatsRow(currentPhase: Int, total: Int, health: Int) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        listOf("Fase" to "$currentPhase/$total", "Salud" to "$health%").forEach { (label, value) ->
            Card(colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard), shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(value, color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(label, color = AppColors.TextSecondary, fontSize = 11.sp)
                }
            }
        }
    }
}