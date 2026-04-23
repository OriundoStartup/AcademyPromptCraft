package org.oriundo.academypromptcraft.navigation

sealed class AppDestinations(val route: String) {
    object Landing : AppDestinations("landing")
    object Login : AppDestinations("login")
    object Register : AppDestinations("register")
    object Dashboard : AppDestinations("dashboard")
    object MyCourses : AppDestinations("my_courses")
    object CourseDetail : AppDestinations("course/{courseId}") {
        fun createRoute(id: String) = "course/$id"
    }
    object Lesson : AppDestinations("lesson/{lessonId}") {
        fun createRoute(id: String) = "lesson/$id"
    }
    object PromptStudio : AppDestinations("prompt_studio")
    object Profile : AppDestinations("profile")
    object SdlcSimulator : AppDestinations("sdlc_simulator")
    object SdlcPhase : AppDestinations("sdlc_phase/{phaseId}") {
        fun createRoute(id: String) = "sdlc_phase/$id"
    }
    object SdlcRequirements : AppDestinations("sdlc_phase_REQUIREMENTS")
    object SdlcDesign : AppDestinations("sdlc_phase_DESIGN")
    object SdlcImplementation : AppDestinations("sdlc_phase_IMPLEMENTATION")
    object SdlcTesting : AppDestinations("sdlc_phase_TESTING")
    object SdlcDeployment : AppDestinations("sdlc_phase_DEPLOYMENT")
    object SdlcMaintenance : AppDestinations("sdlc_phase_MAINTENANCE")
    object SdlcRetrospective : AppDestinations("sdlc_phase_RETROSPECTIVE")
    object SdlcPhaseSummary : AppDestinations("sdlc_summary")
    object SdlcLearnRequirements : AppDestinations("sdlc_learn_REQUIREMENTS")
    object SdlcLearnDesign : AppDestinations("sdlc_learn_DESIGN")
    object SdlcLearnImplementation : AppDestinations("sdlc_learn_IMPLEMENTATION")
    object SdlcLearnTesting : AppDestinations("sdlc_learn_TESTING")
    object SdlcLearnDeployment : AppDestinations("sdlc_learn_DEPLOYMENT")
    object SdlcLearnMaintenance : AppDestinations("sdlc_learn_MAINTENANCE")
    object SdlcLearnRetrospective : AppDestinations("sdlc_learn_RETROSPECTIVE")

    fun fromSdlcLearnRoute(route: String): AppDestinations {
        return when (route.removePrefix("sdlc_learn_")) {
            "REQUIREMENTS" -> SdlcLearnRequirements
            "DESIGN" -> SdlcLearnDesign
            "IMPLEMENTATION" -> SdlcLearnImplementation
            "TESTING" -> SdlcLearnTesting
            "DEPLOYMENT" -> SdlcLearnDeployment
            "MAINTENANCE" -> SdlcLearnMaintenance
            "RETROSPECTIVE" -> SdlcLearnRetrospective
            else -> SdlcLearnRequirements
        }
    }

    fun fromSdlcPhaseRoute(route: String): AppDestinations {
        return when (route.removePrefix("sdlc_phase_")) {
            "REQUIREMENTS" -> SdlcRequirements
            "DESIGN" -> SdlcDesign
            "IMPLEMENTATION" -> SdlcImplementation
            "TESTING" -> SdlcTesting
            "DEPLOYMENT" -> SdlcDeployment
            "MAINTENANCE" -> SdlcMaintenance
            "RETROSPECTIVE" -> SdlcRetrospective
            else -> SdlcPhase
        }
    }
}