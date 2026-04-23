package org.oriundo.academypromptcraft.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import org.oriundo.academypromptcraft.ui.auth.AuthViewModel
import org.oriundo.academypromptcraft.ui.auth.LoginScreen
import org.oriundo.academypromptcraft.ui.auth.RegisterScreen
import org.oriundo.academypromptcraft.ui.courses.CourseDetailScreen
import org.oriundo.academypromptcraft.ui.courses.MyCoursesScreen
import org.oriundo.academypromptcraft.ui.dashboard.DashboardScreen
import org.oriundo.academypromptcraft.ui.dashboard.DashboardViewModel
import org.oriundo.academypromptcraft.ui.lessons.LessonScreen
import org.oriundo.academypromptcraft.ui.profile.ProfileScreen
import org.oriundo.academypromptcraft.ui.profile.ProfileViewModel
import org.oriundo.academypromptcraft.ui.promptstudio.PromptStudioScreen
import org.oriundo.academypromptcraft.ui.promptstudio.PromptStudioViewModel
import org.oriundo.academypromptcraft.ui.sdlc.SdlcPhaseScreen
import org.oriundo.academypromptcraft.ui.sdlc.SdlcSimulatorScreen
import org.oriundo.academypromptcraft.ui.sdlc.SdlcViewModel
import org.oriundo.academypromptcraft.ui.sdlc.PhaseContentScreen

@Composable
fun AppNavHost(
    navController: NavigationController = NavigationController()
) {
    val authViewModel = AuthViewModel()
    val dashboardViewModel = DashboardViewModel()
    val promptStudioViewModel = PromptStudioViewModel()

    val authState = authViewModel.state
    val dashboardState = dashboardViewModel.state
    val promptStudioState = promptStudioViewModel.state
    val profileViewModel = ProfileViewModel()
    val profileState = profileViewModel.state
    val sdlcViewModel = SdlcViewModel()
    val sdlcState = sdlcViewModel.state

    val currentDestination by navController.current.collectAsState()

    CompositionLocalProvider(LocalNavController provides navController) {
        when (val dest = currentDestination) {
            is AppDestinations.Landing -> {
                org.oriundo.academypromptcraft.ui.web.LandingPage()
            }
            is AppDestinations.Login -> {
                LoginScreen(
                    state = authState,
                    onLogin = { email, pass -> authViewModel.login(email, pass) },
                    onNavigateToRegister = { navController.navigate(AppDestinations.Register) }
                )
            }
            is AppDestinations.Register -> {
                RegisterScreen(
                    state = authState,
                    onRegister = { name, email, pass -> authViewModel.register(name, email, pass) },
                    onNavigateToLogin = { navController.navigate(AppDestinations.Login) }
                )
            }
            is AppDestinations.Dashboard -> {
                DashboardScreen(
                    state = dashboardState,
                    currentRoute = dest.route,
                    onNavigate = { route -> 
val target = when(route) {
                             "landing" -> AppDestinations.Landing
                             "login" -> AppDestinations.Login
                             "register" -> AppDestinations.Register
                             "dashboard" -> AppDestinations.Dashboard
                             "my_courses" -> AppDestinations.MyCourses
                             "prompt_studio" -> AppDestinations.PromptStudio
                             "profile" -> AppDestinations.Profile
                             "sdlc_simulator" -> AppDestinations.SdlcSimulator
                             else -> AppDestinations.Dashboard
                        }
                        navController.navigate(target)
                    }
                )
            }
            is AppDestinations.MyCourses -> {
                MyCoursesScreen(
                    state = dashboardState,
                    onNavigate = { route -> 
val target = when(route) {
                             "landing" -> AppDestinations.Landing
                             "login" -> AppDestinations.Login
                             "register" -> AppDestinations.Register
                             "dashboard" -> AppDestinations.Dashboard
                             "my_courses" -> AppDestinations.MyCourses
                             "prompt_studio" -> AppDestinations.PromptStudio
                             "profile" -> AppDestinations.Profile
                             "sdlc_simulator" -> AppDestinations.SdlcSimulator
                             else -> AppDestinations.Dashboard
                        }
                        navController.navigate(target)
                    }
                )
            }
            is AppDestinations.CourseDetail -> {
                val courseId = dest.route.removePrefix("course/")
                CourseDetailScreen(
                    courseId = courseId,
                    onBack = { navController.navigateBack() },
                    onLessonClick = { lessonId -> navController.navigate(AppDestinations.Lesson) }
                )
            }
            is AppDestinations.Lesson -> {
                val lessonId = dest.route.removePrefix("lesson/")
                LessonScreen(
                    lessonId = lessonId,
                    onBack = { navController.navigateBack() },
                    onNavigate = { route -> 
val target = when(route) {
                             "landing" -> AppDestinations.Landing
                             "login" -> AppDestinations.Login
                             "register" -> AppDestinations.Register
                             "dashboard" -> AppDestinations.Dashboard
                             "my_courses" -> AppDestinations.MyCourses
                             "prompt_studio" -> AppDestinations.PromptStudio
                             "profile" -> AppDestinations.Profile
                             "sdlc_simulator" -> AppDestinations.SdlcSimulator
                             else -> AppDestinations.Dashboard
                        }
                        navController.navigate(target)
                    }
                )
            }
            is AppDestinations.PromptStudio -> {
                PromptStudioScreen(
                    state = promptStudioState,
                    onSelectTemplate = { promptStudioViewModel.selectTemplate(it) },
                    onUpdateVariable = { k, v -> promptStudioViewModel.updateVariable(k, v) },
                    onBuildPrompt = { promptStudioViewModel.buildPrompt() },
                    onSetSearchQuery = { promptStudioViewModel.setSearchQuery(it) },
                    onSetCategory = { promptStudioViewModel.setSelectedCategory(it) }
                )
            }
is AppDestinations.Profile -> {
                ProfileScreen(
                    state = profileState,
                    onNavigate = { route -> 
                        val target = when(route) {
                            "landing" -> AppDestinations.Landing
                            "login" -> AppDestinations.Login
                            "register" -> AppDestinations.Register
                            "dashboard" -> AppDestinations.Dashboard
                            "my_courses" -> AppDestinations.MyCourses
                            "prompt_studio" -> AppDestinations.PromptStudio
                            "profile" -> AppDestinations.Profile
                            "sdlc_simulator" -> AppDestinations.SdlcSimulator
                            else -> AppDestinations.Dashboard
                        }
                        navController.navigate(target)
                    }
                )
            }
            is AppDestinations.SdlcSimulator -> {
                SdlcSimulatorScreen(
                    navController = navController,
                    viewModel = sdlcViewModel
                )
            }
            is AppDestinations.SdlcRequirements -> {
                SdlcPhaseScreen(
                    phaseId = "REQUIREMENTS",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcDesign -> {
                SdlcPhaseScreen(
                    phaseId = "DESIGN",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcImplementation -> {
                SdlcPhaseScreen(
                    phaseId = "IMPLEMENTATION",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcTesting -> {
                SdlcPhaseScreen(
                    phaseId = "TESTING",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcDeployment -> {
                SdlcPhaseScreen(
                    phaseId = "DEPLOYMENT",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcMaintenance -> {
                SdlcPhaseScreen(
                    phaseId = "MAINTENANCE",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcRetrospective -> {
                SdlcPhaseScreen(
                    phaseId = "RETROSPECTIVE",
                    viewModel = sdlcViewModel,
                    navController = navController
                )
            }
            is AppDestinations.SdlcLearnRequirements -> {
                PhaseContentScreen(phaseId = "REQUIREMENTS", navController = navController)
            }
            is AppDestinations.SdlcLearnDesign -> {
                PhaseContentScreen(phaseId = "DESIGN", navController = navController)
            }
            is AppDestinations.SdlcLearnImplementation -> {
                PhaseContentScreen(phaseId = "IMPLEMENTATION", navController = navController)
            }
            is AppDestinations.SdlcLearnTesting -> {
                PhaseContentScreen(phaseId = "TESTING", navController = navController)
            }
            is AppDestinations.SdlcLearnDeployment -> {
                PhaseContentScreen(phaseId = "DEPLOYMENT", navController = navController)
            }
            is AppDestinations.SdlcLearnMaintenance -> {
                PhaseContentScreen(phaseId = "MAINTENANCE", navController = navController)
            }
            is AppDestinations.SdlcLearnRetrospective -> {
                PhaseContentScreen(phaseId = "RETROSPECTIVE", navController = navController)
            }
            else -> {
                if (dest.route.startsWith("sdlc_phase/")) {
                    val phaseId = dest.route.removePrefix("sdlc_phase/")
                    org.oriundo.academypromptcraft.ui.sdlc.SdlcPhaseScreen(
                        phaseId = phaseId,
                        viewModel = sdlcViewModel,
                        navController = navController
                    )
                }
            }
        }
    }
}