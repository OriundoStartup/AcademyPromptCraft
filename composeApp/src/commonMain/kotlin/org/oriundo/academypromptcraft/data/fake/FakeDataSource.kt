package org.oriundo.academypromptcraft.data.fake

import org.oriundo.academypromptcraft.domain.model.*

object FakeDataSource {

    private val now = 1704067200000L // Use fixed timestamp for demo

    val currentUser = User(
        id = "user-001",
        name = "Carlos Rivera",
        email = "carlos@ejemplo.com",
        enrolledCourseIds = listOf("course-foundations-001"),
        completedLessonIds = listOf("lesson-001-01", "lesson-001-02"),
        createdAt = now - 86400000L * 7
    )

    val courses: List<Course> by lazy {
        listOf(
            Course(
                id = "course-foundations-001",
                title = "Fundamentos de IA",
                description = "Aprende los fundamentos de IA y prompt engineering.",
                route = CourseRoute.FOUNDATIONS,
                modules = foundationsModules,
                durationMinutes = 1800,
                level = Level.BEGINNER,
                tags = listOf("IA", "Prompt Engineering", "MVC")
            ),
            Course(
                id = "course-development-001",
                title = "Desarrollo con IA",
                description = "Construye apps completas con IA y Compose.",
                route = CourseRoute.DEVELOPMENT,
                modules = developmentModules,
                durationMinutes = 2400,
                level = Level.INTERMEDIATE,
                tags = listOf("Compose", "KMP", "Firebase")
            ),
            Course(
                id = "course-production-001",
                title = "Producción Real",
                description = "Despliega tu app a producción.",
                route = CourseRoute.PRODUCTION,
                modules = productionModules,
                durationMinutes = 1200,
                level = Level.ADVANCED,
                tags = listOf("Deploy", "CI/CD", "Analytics")
            )
        )
    }

    val promptTemplates: List<PromptTemplate> by lazy {
        listOf(
            PromptTemplate(
                id = "prompt-arch-001",
                title = "Diseña arquitectura MVC",
                category = PromptCategory.ARCHITECTURE,
                systemPrompt = "Eres un experto arquitecto de software.",
                userPromptTemplate = "Diseña MVC para {{APP_TYPE}} con {{FEATURES}}.",
                variables = listOf("APP_TYPE", "FEATURES"),
                exampleOutput = "// Model\n// View\n// Controller",
                skill = "MVC"
            ),
            PromptTemplate(
                id = "prompt-ui-001",
                title = "Componente Compose",
                category = PromptCategory.UI_DESIGN,
                systemPrompt = "Eres experto en Compose.",
                userPromptTemplate = "Crea {{COMPONENT_TYPE}} para {{APP_CONTEXT}}.",
                variables = listOf("COMPONENT_TYPE", "APP_CONTEXT"),
                exampleOutput = "@Composable fun Component() { }",
                skill = "Compose"
            ),
            PromptTemplate(
                id = "prompt-test-001",
                title = "Test unitarios",
                category = PromptCategory.TESTING,
                systemPrompt = "Eres experto en testing.",
                userPromptTemplate = "Tests para {{CLASS_NAME}}: {{USE_CASES}}.",
                variables = listOf("CLASS_NAME", "USE_CASES"),
                exampleOutput = "@Test fun testMethod() { }",
                skill = "Testing"
            ),
            PromptTemplate(
                id = "prompt-debug-001",
                title = "Debugging",
                category = PromptCategory.DEBUGGING,
                systemPrompt = "Eres experto debuggeador.",
                userPromptTemplate = "Encuentra bug en: {{CODE}}, error: {{ERROR}}",
                variables = listOf("CODE", "ERROR"),
                exampleOutput = "El problema está en línea X. Usa copy().",
                skill = "Debugging"
            )
        )
    }

    private val foundationsModules = listOf(
        Module("mod-001-01", 1, "Introducción a la IA", "Qué es la IA", listOf(
            Lesson("lesson-001-01", 1, "¿Qué es la IA?", LessonType.VIDEO, 15, "Intro", isCompleted = true),
            Lesson("lesson-001-02", 2, "Historia", LessonType.READING, 10, "Historia"),
            Lesson("lesson-001-03", 3, "Tu primer prompt", LessonType.PROMPT_LAB, 20, "Crea un prompt", "Crea prompt sobre variable")
        )),
        Module("mod-001-02", 2, "Prompt Engineering", "Comunicarte con IA", listOf(
            Lesson("lesson-001-04", 1, "Anatomía", LessonType.VIDEO, 18, "Estructura"),
            Lesson("lesson-001-05", 2, "Few-shot", LessonType.READING, 12, "Ejemplos"),
            Lesson("lesson-001-06", 3, "Chain-of-thought", LessonType.PROMPT_LAB, 25, "Razonamiento", "Prompt step-by-step")
        )),
        Module("mod-001-03", 3, "Patrones Arquitectónicos", "MVC, MVVM, Clean", listOf(
            Lesson("lesson-001-07", 1, "MVC básico", LessonType.VIDEO, 20, "Model-View"),
            Lesson("lesson-001-08", 2, "MVVM", LessonType.VIDEO, 22, "ViewModel"),
            Lesson("lesson-001-09", 3, "Clean Arch", LessonType.READING, 15, "Capas")
        )),
        Module("mod-001-04", 4, "Skills Profesionales", "Git, code review", listOf(
            Lesson("lesson-001-10", 1, "Git-flow", LessonType.VIDEO, 18, "Branches"),
            Lesson("lesson-001-11", 2, "Code review", LessonType.READING, 12, "Reviews"),
            Lesson("lesson-001-12", 3, "Debugging con IA", LessonType.PROMPT_LAB, 20, "Debug", "Analiza NullPointer")
        )),
        Module("mod-001-05", 5, "Tu Proyecto", "Planifica tu app", listOf(
            Lesson("lesson-001-13", 1, "Definición", LessonType.VIDEO, 15, "Qué construir"),
            Lesson("lesson-001-14", 2, "Specs", LessonType.READING, 10, "Documenta"),
            Lesson("lesson-001-15", 3, "Scaffold", LessonType.CODING_CHALLENGE, 30, "Crea proyecto")
        ))
    )

    private val developmentModules = listOf(
        Module("mod-002-01", 1, "Compose Multiplatform", "KMP", listOf(
            Lesson("lesson-002-01", 1, "Intro KMP", LessonType.VIDEO, 20, "Kotlin"),
            Lesson("lesson-002-02", 2, "Configurar", LessonType.CODING_CHALLENGE, 30, "Config"),
            Lesson("lesson-002-03", 3, "Compartir UI", LessonType.PROMPT_LAB, 25, "Comparte", "Comparte código")
        )),
        Module("mod-002-02", 2, "Integración IA", "Conecta IA", listOf(
            Lesson("lesson-002-04", 1, "APIs de IA", LessonType.VIDEO, 18, "APIs"),
            Lesson("lesson-002-05", 2, "API keys", LessonType.READING, 10, "Keys"),
            Lesson("lesson-002-06", 3, "Integración", LessonType.CODING_CHALLENGE, 30, "Integra")
        ))
    )

    private val productionModules = listOf(
        Module("mod-003-01", 1, "Deploy Web", "Producción", listOf(
            Lesson("lesson-003-01", 1, "Vercel", LessonType.VIDEO, 15, "Despliega"),
            Lesson("lesson-003-02", 2, "GitHub Actions", LessonType.CODING_CHALLENGE, 25, "CI/CD")
        )),
        Module("mod-003-02", 2, "Analytics", "Métricas", listOf(
            Lesson("lesson-003-03", 1, "Firebase", LessonType.VIDEO, 18, "Analytics"),
            Lesson("lesson-003-04", 2, "Crashlytics", LessonType.READING, 12, "Errores")
        ))
    )

    fun getCourseById(id: String): Course? = courses.find { it.id == id }

    fun getModuleById(id: String): Module? = courses.flatMap { it.modules }.find { it.id == id }

    fun getLessonById(id: String): Lesson? = courses.flatMap { course -> 
        course.modules.flatMap { module -> module.lessons }
    }.find { it.id == id }

    fun getLessonsForModule(moduleId: String): List<Lesson> = getModuleById(moduleId)?.lessons ?: emptyList()

    fun getModulesForCourse(courseId: String): List<Module> = getCourseById(courseId)?.modules ?: emptyList()

    fun getPromptTemplateById(id: String): PromptTemplate? = promptTemplates.find { it.id == id }

    fun getPromptTemplatesByCategory(category: PromptCategory): List<PromptTemplate> = 
        promptTemplates.filter { it.category == category }
}