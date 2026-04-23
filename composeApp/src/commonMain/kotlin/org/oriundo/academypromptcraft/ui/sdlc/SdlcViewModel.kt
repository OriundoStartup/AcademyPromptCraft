package org.oriundo.academypromptcraft.ui.sdlc

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.oriundo.academypromptcraft.data.fake.sdlc.SdlcContent
import org.oriundo.academypromptcraft.domain.model.sdlc.*

data class SdlcState(
    val project: SdlcProject = SdlcContent.SDLC_PROJECT,
    val currentPhase: SdlcPhase? = null,
    val currentChallenge: SdlcChallenge? = null,
    val lastConsequence: ChallengeConsequence? = null,
    val showConsequence: Boolean = false,
    val totalXp: Int = 0,
    val projectHealth: Int = 100,
    val isLoading: Boolean = false,
    val phaseSummary: PhaseSummaryData? = null
)

data class PhaseSummaryData(
    val phaseId: SdlcPhaseId,
    val phaseTitle: String,
    val xpEarned: Int,
    val healthDelta: Int,
    val lessonsLearned: List<String>,
    val challengesCompleted: Int,
    val isLastPhase: Boolean
)

private var currentPhaseXp = 0
private var currentPhaseHealthStart = 100

class SdlcViewModel : ViewModel() {

    var state by mutableStateOf(SdlcState())
        private set

    init {
        loadProject()
    }

    private fun loadProject() {
        val project = SdlcContent.SDLC_PROJECT
        val phases = project.phases.map { phase ->
            phase.copy(isUnlocked = true, isCompleted = false)
        }
        val updatedProject = project.copy(phases = phases)
        state = state.copy(
            project = updatedProject,
            projectHealth = 100,
            totalXp = 0,
            isLoading = false,
            phaseSummary = null,
            currentPhase = null,
            currentChallenge = null,
            showConsequence = false,
            lastConsequence = null
        )
        currentPhaseXp = 0
        currentPhaseHealthStart = 100
    }

    fun loadPhase(phaseId: SdlcPhaseId) {
        val targetPhase = state.project.phases.find { it.id == phaseId }
        if (targetPhase == null) {
            return
        }

        val challenge = targetPhase.challenges.firstOrNull()
        if (challenge == null) {
            return
        }

        currentPhaseXp = 0
        currentPhaseHealthStart = state.projectHealth

        state = state.copy(
            currentPhase = targetPhase,
            currentChallenge = challenge,
            showConsequence = false,
            lastConsequence = null
        )
    }

    fun submitDecision(challengeId: String, optionId: String) {
        val challenge = state.currentChallenge ?: return
        if (challenge.id != challengeId) return

        val selectedOption = challenge.options.find { it.id == optionId } ?: return
        val consequence = if (selectedOption.isCorrect) {
            challenge.consequence
        } else {
            ChallengeConsequence(
                type = selectedOption.consequenceType,
                title = "Resultado subóptimo",
                description = selectedOption.consequenceText,
                projectHealthDelta = when (selectedOption.consequenceType) {
                    ConsequenceType.CRITICAL_FAIL -> -20
                    ConsequenceType.WARNING -> -10
                    ConsequenceType.SUCCESS -> 5
                },
                timelineImpact = "El equipo siente el impacto.",
                learnNote = "La próxima vez considera más opciones."
            )
        }

        val newHealth = (state.projectHealth + consequence.projectHealthDelta).coerceIn(0, 100)
        val xpGained = if (selectedOption.isCorrect) challenge.xpReward else 0
        currentPhaseXp += xpGained
        val newTotalXp = state.totalXp + xpGained

        state = state.copy(
            lastConsequence = consequence,
            showConsequence = true,
            projectHealth = newHealth,
            totalXp = newTotalXp
        )
    }

    fun dismissConsequence() {
        state = state.copy(showConsequence = false)
    }

    fun completeChallenge() {
        val currentPhase = state.currentPhase ?: return
        val currentChallenge = state.currentChallenge ?: return

        val challengeIndex = currentPhase.challenges.indexOf(currentChallenge)
        val hasMoreChallenges = challengeIndex + 1 < currentPhase.challenges.size

        if (hasMoreChallenges) {
            val nextChallenge = currentPhase.challenges[challengeIndex + 1]
            state = state.copy(
                currentChallenge = nextChallenge,
                showConsequence = false
            )
        } else {
            completePhase(currentPhase.id)
        }
    }

    fun completePhase(phaseId: SdlcPhaseId) {
        val phase = state.currentPhase ?: return
        val lessonsList = phase.challenges.mapNotNull { it.consequence.learnNote }.distinct()

        val healthDelta = state.projectHealth - currentPhaseHealthStart
        val phaseIndex = state.project.phases.indexOfFirst { it.id == phaseId }
        val isLastPhase = phaseIndex + 1 >= state.project.phases.size

        val summary = PhaseSummaryData(
            phaseId = phaseId,
            phaseTitle = phase.title,
            xpEarned = currentPhaseXp,
            healthDelta = healthDelta,
            lessonsLearned = lessonsList,
            challengesCompleted = phase.challenges.size,
            isLastPhase = isLastPhase
        )

        val updatedPhases = state.project.phases.map { p ->
            if (p.id == phaseId) {
                p.copy(isCompleted = true, score = currentPhaseXp)
            } else {
                p
            }
        }

        val phaseIdx = updatedPhases.indexOfFirst { it.id == phaseId }
        val nextPhases = if (phaseIdx + 1 < updatedPhases.size) {
            updatedPhases.toMutableList().apply {
                set(phaseIdx + 1, updatedPhases[phaseIdx + 1].copy(isUnlocked = true))
            }
        } else {
            updatedPhases
        }

        state = state.copy(
            project = state.project.copy(phases = nextPhases),
            currentPhase = null,
            currentChallenge = null,
            showConsequence = false,
            phaseSummary = summary
        )
    }

    fun dismissSummary() {
        state = state.copy(phaseSummary = null)
    }

    fun goToNextPhase(): String? {
        val summary = state.phaseSummary ?: return null
        if (summary.isLastPhase) {
            state = state.copy(phaseSummary = null)
            return null
        }

        val currentPhaseIndex = state.project.phases.indexOfFirst { it.id == summary.phaseId }
        if (currentPhaseIndex + 1 < state.project.phases.size) {
            val nextPhase = state.project.phases[currentPhaseIndex + 1]
            state = state.copy(phaseSummary = null)
            loadPhase(nextPhase.id)
            return nextPhase.id.name.lowercase()
        }
        return null
    }

    fun startNewProject() {
        loadProject()
    }
}