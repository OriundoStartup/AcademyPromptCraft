package org.oriundo.academypromptcraft.navigation

import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NavigationController {
    private val _current = MutableStateFlow<AppDestinations>(AppDestinations.Landing)
    val current: StateFlow<AppDestinations> = _current.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppDestinations>>(emptyList())

    fun navigate(destination: AppDestinations) {
        _backStack.value = _backStack.value + _current.value
        _current.value = destination
    }

    fun navigateBack(): Boolean {
        val stack = _backStack.value
        return if (stack.isNotEmpty()) {
            _current.value = stack.last()
            _backStack.value = stack.dropLast(1)
            true
        } else false
    }

    fun navigateAndClearStack(destination: AppDestinations) {
        _backStack.value = emptyList()
        _current.value = destination
    }

    fun navigateToRoute(route: String) {
        val dest = when {
            route.startsWith("sdlc_phase_") -> when (route.removePrefix("sdlc_phase_")) {
                "REQUIREMENTS" -> AppDestinations.SdlcRequirements
                "DESIGN" -> AppDestinations.SdlcDesign
                "IMPLEMENTATION" -> AppDestinations.SdlcImplementation
                "TESTING" -> AppDestinations.SdlcTesting
                "DEPLOYMENT" -> AppDestinations.SdlcDeployment
                "MAINTENANCE" -> AppDestinations.SdlcMaintenance
                "RETROSPECTIVE" -> AppDestinations.SdlcRetrospective
                else -> null
            }
            route.startsWith("sdlc_learn_") -> {
                val phaseName = route.removePrefix("sdlc_learn_")
                when (phaseName) {
                    "REQUIREMENTS" -> AppDestinations.SdlcLearnRequirements
                    "DESIGN" -> AppDestinations.SdlcLearnDesign
                    "IMPLEMENTATION" -> AppDestinations.SdlcLearnImplementation
                    "TESTING" -> AppDestinations.SdlcLearnTesting
                    "DEPLOYMENT" -> AppDestinations.SdlcLearnDeployment
                    "MAINTENANCE" -> AppDestinations.SdlcLearnMaintenance
                    "RETROSPECTIVE" -> AppDestinations.SdlcLearnRetrospective
                    else -> null
                }
            }
            else -> when (route) {
                "landing" -> AppDestinations.Landing
                "login" -> AppDestinations.Login
                "register" -> AppDestinations.Register
                "dashboard" -> AppDestinations.Dashboard
                "my_courses" -> AppDestinations.MyCourses
                "prompt_studio" -> AppDestinations.PromptStudio
                "profile" -> AppDestinations.Profile
                "sdlc_simulator" -> AppDestinations.SdlcSimulator
                else -> null
            }
        }
        if (dest != null) {
            navigate(dest)
        }
    }
}

val LocalNavController = staticCompositionLocalOf<NavigationController> {
    error("No NavigationController provided")
}