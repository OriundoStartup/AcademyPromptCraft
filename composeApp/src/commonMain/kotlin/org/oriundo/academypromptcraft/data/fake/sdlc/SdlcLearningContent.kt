package org.oriundo.academypromptcraft.data.fake.sdlc

import org.oriundo.academypromptcraft.domain.model.sdlc.*

object SdlcLearningContent {

    private val requirementsContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.REQUIREMENTS,
        title = "Requirements",
        subtitle = "Análisis y Definición",
        description = "La fase de requirements es la base de todo proyecto exitoso. Aquí definimos QUÉ vamos a construir y PARA QUIÉN.",
        learningObjectives = listOf(
            "Entender la diferencia entre requirements funcionales y no funcionales",
            "Aprender a escribir user stories efectivas",
            "Dominar técnicas de elicitación de requisitos",
            "Priorizar features usando métodos ágiles"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "User Stories",
                description = "Descripción corta de una funcionalidad desde la perspectiva del usuario",
                example = "Como [usuario], quiero [acción] para [beneficio]"
            ),
            KeyConcept(
                title = "MVP (Minimum Viable Product)",
                description = "La versión más simple del producto que proporciona valor al usuario",
                example = "Netflix: Ver películas → Recomendaciones → Perfiles"
            ),
            KeyConcept(
                title = "Acceptance Criteria",
                description = "Condiciones que deben cumplirse para aceptar una feature como completa",
                example = "El login debe funcionar en menos de 3 segundos"
            ),
            KeyConcept(
                title = "Definition of Done (DoD)",
                description = "Criterios que determinan cuándo una tarea está completamente terminada",
                example = " Código, Tests, Documentación, Code Review aprobados"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Involucra al usuario final",
                description = "Habla directamente con quienes usarán el producto",
                whyItMatters = "Reduce malentendidos y aumenta la satisfacción"
            ),
            BestPractice(
                title = "Prioriza con ROI",
                description = "Calcula el retorno de inversión de cada feature",
                whyItMatters = "Máximo valor con mínimo esfuerzo"
            ),
            BestPractice(
                title = "Mantén los requirements cortos",
                description = "Cada requirement debe ser simple y verificable",
                whyItMatters = "Easy de entender y testear"
            ),
            BestPractice(
                title = "Usa formato estándar",
                description = "Templates consistentes para todos los requirements",
                whyItMatters = "Facilita la comunicación del equipo"
            )
        ),
        tips = listOf(
            "Usa tarjetas CRC para brainstorming con stakeholders",
            "El formato 'Como usuario quiero... para...' es universal",
            "Prioriza siempre las features core primero",
            "No asumas que sabes lo que necesita el usuario",
            "Documenta las decisiones de negocio junto con los requirements"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Escribir requirements demasiado vagos",
                correctApproach = "Ser específico y medible: 'El usuario debe poder iniciar sesión'",
                consequences = "Desarrolladores confundidos, retrabajo, retrasos"
            ),
            CommonMistake(
                mistake = "Olvidar los casos de borde",
                correctApproach = "Considerar qué pasa cuando las cosas fallan",
                consequences = "Bugs en producción, usuarios frustrados"
            ),
            CommonMistake(
                mistake = "No priorizar",
                correctApproach = "Ordenar por valor de negocio y esfuerzo",
                consequences = "Proyecto inflado, deadline perdido"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Agile Requirements Guide",
                url = "https://www.atlassian.com/agile/requirements",
                type = ResourceType.GUIDE
            ),
            ReadingResource(
                title = "User Story Mapping",
                url = "https://www.jpattonassociates.com/the-new-backlog/",
                type = ResourceType.ARTICLE
            )
        )
    )

    private val designContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.DESIGN,
        title = "Design",
        subtitle = "Arquitectura y UX",
        description = "La fase de diseño define CÓMO construiremos el sistema. Incluye arquitectura técnica y experiencia de usuario.",
        learningObjectives = listOf(
            "Comprender patrones de arquitectura modernos",
            "Diseñar interfaces centradas en el usuario",
            "Aplicar principios de usabilidad",
            "Crear wireframes y prototipos"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "Clean Architecture",
                description = "Organización en capas independientes para maximizar mantenibilidad",
                example = "Presentation → Domain → Data"
            ),
            KeyConcept(
                title = "MVVM Pattern",
                description = "Patrón que separa la UI de la lógica de negocio",
                example = "View ← ViewModel ← Model"
            ),
            KeyConcept(
                title = "Design System",
                description = "Colección de componentes reutilizables con reglas consistentes",
                example = "Colores, tipografía, spacing, componentes"
            ),
            KeyConcept(
                title = "User Flow",
                description = "Secuencia de pasos que el usuario sigue para completar una tarea",
                example = "Login → Dashboard → Perfil → Configuración"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Mobile-first",
                description = "Diseña primero para móvil, luego escala",
                whyItMatters = "Es más fácil escalar hacia arriba"
            ),
            BestPractice(
                title = "3-click rule",
                description = "El usuario debe alcanzar cualquier función en 3 clicks",
                whyItMatters = "Mejor UX, mayor engagement"
            ),
            BestPractice(
                title = "Consistencia visual",
                description = "Mantén elementos similares con apariencia similar",
                whyItMatters = "UX predecible y accesible"
            ),
            BestPractice(
                title = "Documenta decisiones",
                description = "Guarda el 'por qué' de cada decisión de diseño",
                whyItMatters = "Facilita mantenimiento y onboarding"
            )
        ),
        tips = listOf(
            "Dibuja antes de codificar",
            "Muestra prototipos a usuarios reales temprano",
            "Usa herramientas como Figma o Adobe XD",
            "Elige 2-3 colores principales",
            "Mantén el diseño simple y limpio"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Diseño sobrecargado",
                correctApproach = "Menos es más: cada elemento debe tener propósito",
                consequences = "UX confuse, usuarios perdidos"
            ),
            CommonMistake(
                mistake = "Ignorar accessibility",
                correctApproach = "Diseña para todos los usuarios",
                consequences = "Excluyes usuarios, problemas legales"
            ),
            CommonMistake(
                mistake = "No pensar en escalar",
                correctApproach = "Arquitectura flexible desde el inicio",
                consequences = "Refactorización costosa después"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Material Design Guidelines",
                url = "https://m3.material.io/",
                type = ResourceType.GUIDE
            ),
            ReadingResource(
                title = "Clean Architecture",
                url = "https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html",
                type = ResourceType.ARTICLE
            )
        )
    )

    private val implementationContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.IMPLEMENTATION,
        title = "Implementation",
        subtitle = "Desarrollo",
        description = "La fase de implementación es donde concretamos el código. Transformamos specs en software funcional.",
        learningObjectives = listOf(
            "Aplicar Clean Code y boas prácticas",
            "Escribir código mantenible",
            "Implementar tests unitarios",
            "Realizar code reviews efectivos"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "Clean Code",
                description = "Código legible, simple y que hace una sola cosa bien",
                example = "Nombres descriptivos, funciones pequeñas"
            ),
            KeyConcept(
                title = "SOLID Principles",
                description = "5 principios para código orientado a objetos robusto",
                example = "S: Single Responsibility, O: Open/Closed"
            ),
            KeyConcept(
                title = "Test Driven Development (TDD)",
                description = "Escribir tests antes del código",
                example = "Red → Green → Refactor"
            ),
            KeyConcept(
                title = "Code Review",
                description = "Revisión sistemática del código por pares",
                example = "Feedback constructivo, estándares"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Funciones pequeñas",
                description = "Cada función hace una sola cosa",
                whyItMatters = "Más fácil de testear y mantener"
            ),
            BestPractice(
                title = "Nombres descriptivos",
                description = "El código debe leerse como prosa",
                whyItMatters = "Reduce necesidad de comentarios"
            ),
            BestPractice(
                title = "DRY (Don't Repeat Yourself)",
                description = "Extrae código duplicado a funciones reutilizables",
                whyItMatters = "Mantenimiento centralizado"
            ),
            BestPractice(
                title = "Comenta el por qué, no el qué",
                description = "Explica decisiones complejas, no código obvio",
                whyItMatters = "El código dice qué, los comentarios dicen por qué"
            )
        ),
        tips = listOf(
            "Codea como si el siguiente développeur fueras tú",
            "Usa linters y formatters automáticos",
            "Commit pequeños y frecuentes",
            "Busca feedback temprano",
            "Refactoriza después de funcionando"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Nombres vagos (data, temp, stuff)",
                correctApproach = "Nombres que indican propósito",
                consequences = "Código difícil de leer"
            ),
            CommonMistake(
                mistake = "Funciones largas",
                correctApproach = "Menos de 20 líneas por función",
                consequences = "Difícil de testear y debuggear"
            ),
            CommonMistake(
                mistake = "No escribir tests",
                correctApproach = "TDD o al menos tests básicos",
                consequences = "Bugs recurrentes, miedo a refactorizar"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Clean Code Book",
                url = "https://www.oreilly.com/library/view/clean-code/9780134685992/",
                type = ResourceType.BOOK
            ),
            ReadingResource(
                title = "Kotlin Best Practices",
                url = "https://kotlinlang.org/docs/coding-conventions.html",
                type = ResourceType.GUIDE
            )
        )
    )

    private val testingContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.TESTING,
        title = "Testing",
        subtitle = "QA y Validación",
        description = "La fase de testing verifica que el software funciona correctamente y cumple con los requirements.",
        learningObjectives = listOf(
            "Comprender tipos de testing",
            "Escribir tests automatizados",
            "Diseñar estrategias de testing",
            "Reportar bugs efectivamente"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "Unit Tests",
                description = "Tests de la unidad más pequeña de código",
                example = "Testear una función específica"
            ),
            KeyConcept(
                title = "Integration Tests",
                description = "Tests que verifican cómo trabajan juntos los componentes",
                example = "Testear la base de datos con el repositorio"
            ),
            KeyConcept(
                title = "E2E Tests",
                description = "Tests de principio a fin del flujo de usuario",
                example = "Testear login completo"
            ),
            KeyConcept(
                title = "Test Coverage",
                description = "Porcentaje del código que se ejecuta en tests",
                example = "80% coverage es un buen objetivo"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Arrange-Act-Assert",
                description = "Estructura estándar para tests",
                whyItMatters = "Tests claros y mantenibles"
            ),
            BestPractice(
                title = "Tests independientes",
                description = "Cada test debe poder correr solo",
                whyItMatters = "No hay order dependency"
            ),
            BestPractice(
                title = "Naming describing",
                description = "Nombre que dice qué prueba",
                whyItMatters = "Documentación automática"
            ),
            BestPractice(
                title = "Testea casos edge",
                description = "No solo el Happy Path",
                whyItMatters = "Menos bugs en producción"
            )
        ),
        tips = listOf(
            "80/20: 80% unit tests, 20% integration",
            "Mocks para dependencias externas",
            "Testea el comportamiento, no la implementación",
            " CI con tests automáticos",
            "Feature flags para testing incremental"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Solo Happy Path",
                correctApproach = "Testea también casos de error",
                consequences = "Usuarios ven errores inesperados"
            ),
            CommonMistake(
                mistake = "Tests flaky",
                correctApproach = "Tests determinísticos",
                consequences = " Confianza en tests = 0"
            ),
            CommonMistake(
                mistake = "No automatizar",
                correctApproach = "CI/CD con tests",
                consequences = "Regresiones no detectadas"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Testing Guide",
                url = "https://kotlinlang.org/docs/jvm-test-overview.html",
                type = ResourceType.GUIDE
            ),
            ReadingResource(
                title = "Test Pyramid",
                url = "https://martinfowler.com/articles/practical-test-pyramid.html",
                type = ResourceType.ARTICLE
            )
        )
    )

    private val deploymentContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.DEPLOYMENT,
        title = "Deployment",
        subtitle = "Lanzamiento",
        description = "La fase de deployment lleva tu código a producción de manera segura y automatizada.",
        learningObjectives = listOf(
            "Dominar CI/CD pipelines",
            "Entender contenedores",
            "Estrategias de deployment",
            "Monitoreo en producción"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "CI/CD",
                description = "Integración y Deployment Continuo",
                example = "Git push → Build → Test → Deploy"
            ),
            KeyConcept(
                title = "Container (Docker)",
                description = "Empaquetado con todas las dependencias",
                example = "Same environment everywhere"
            ),
            KeyConcept(
                title = "Canary Deployment",
                description = "Deploy gradual a un subconjunto de usuarios",
                example = "10% → 50% → 100%"
            ),
            KeyConcept(
                title = "Rollback",
                description = "Revertir a versión anterior si hay problemas",
                example = "Un click para volver atrás"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Infraestructura como Código",
                description = "Terraform, Dockerfiles versionados",
                whyItMatters = "Reproducibilidad, rollback fácil"
            ),
            BestPractice(
                title = "Feature Flags",
                description = "Toggle features sin deploy",
                whyItMatters = "Deploy seguro, testing en prod"
            ),
            BestPractice(
                title = "Zero-downtime Deploy",
                description = "Sin interrumpir servicio",
                whyItMatters = "UX perfecta siempre"
            ),
            BestPractice(
                title = "Monitorización",
                description = "Métricas desde el primer día",
                whyItMatters = "Detecta problemas antes que usuarios"
            )
        ),
        tips = listOf(
            "Automatiza TODO",
            "Secrets en variables de ambiente",
            "Health checks en todos los servicios",
            "Logs estructurados",
            "Alertas basadas en SLOs"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Deploy manual",
                correctApproach = "CI/CD automatizado",
                consequences = "Errores humanos, inconsistencias"
            ),
            CommonMistake(
                mistake = "No tener rollback",
                correctApproach = "Siempre tener plan B",
                consequences = "Downtime prolongado"
            ),
            CommonMistake(
                mistake = "Ignorarimonitoreo",
                correctApproach = "Métricas desde day 1",
                consequences = "No sabes qué pasa en prod"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "12-Factor App",
                url = "https://12factor.net/",
                type = ResourceType.GUIDE
            ),
            ReadingResource(
                title = "DevOps Handbook",
                url = "https://itrevolution.com/the-devops-handbook/",
                type = ResourceType.BOOK
            )
        )
    )

    private val maintenanceContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.MAINTENANCE,
        title = "Maintenance",
        subtitle = "Soporte",
        description = "La fase de mantenimiento asegura que el software siga funcionando correctamente en el tiempo.",
        learningObjectives = listOf(
            "Gestionar technical debt",
            "Priorizar bugs y features",
            "Comunicar efectivamente con stakeholders",
            "Planificar mejoras"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "Technical Debt",
                description = "Costo futuro de decisiones de diseño apresuradas",
                example = "Código legado que dificulta cambios"
            ),
            KeyConcept(
                title = "SLA (Service Level Agreement)",
                description = "Acuerdo de nivel de servicio",
                example = "99.9% uptime = 8.76 horas downtime/año"
            ),
            KeyConcept(
                title = "Incident Management",
                description = "Proceso para manejar problemas en producción",
                example = "Detect → Triage → Fix → Postmortem"
            ),
            KeyConcept(
                title = "Release Notes",
                description = "Documentación de qué hay nuevo",
                example = "Changelog para usuarios"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "20% rule",
                description = "20% del sprint a deuda técnica",
                whyItMatters = "Mantenibilidad a largo plazo"
            ),
            BestPractice(
                title = "Post-mortem blameless",
                description = "Analizar sin Culpar",
                whyItMatters = "Cultura de aprendizaje"
            ),
            BestPractice(
                title = "Feature requests triaje",
                description = "Priorizar por valor y esfuerzo",
                whyItMatters = "Recursos limitados, máximo impacto"
            ),
            BestPractice(
                title = "Documentación actualizada",
                description = "Docs evolucionan con el código",
                whyItMatters = "Onboarding sin dolor"
            )
        ),
        tips = listOf(
            "Automatiza tareas repetitivas",
            "Responde a usuarios rápido",
            "Prioriza experiencias de usuario",
            "Planifica deuda técnica en roadmap",
            "Celebra wins del equipo"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Ignorar deuda técnica",
                correctApproach = "Dedicar tiempo exclusivo",
                consequences = "Velocity decrece, frustración crece"
            ),
            CommonMistake(
                mistake = "No comunicar downtime",
                correctApproach = "Comunicación proactiva",
                consequences = "Usuarios furiosos, pérdida confianza"
            ),
            CommonMistake(
                mistake = "Fire-fighting constante",
                correctApproach = "Tiempo para prevención",
                consequences = "Burnout, rotación alta"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Site Reliability Engineering",
                url = "https://sre.google/",
                type = ResourceType.GUIDE
            ),
            ReadingResource(
                title = "Making Technology Choices",
                url = "https://www.infoq.com/articles/technology-choices/",
                type = ResourceType.ARTICLE
            )
        )
    )

    private val retrospectiveContent = PhaseLearningContent(
        phaseId = SdlcPhaseId.RETROSPECTIVE,
        title = "Retrospective",
        subtitle = "Mejora Continua",
        description = "La retrospectiva es donde el equipo reflexiona sobre qué funcionó, qué no, y cómo mejorar.",
        learningObjectives = listOf(
            "Facilitar retros efetivas",
            "Identificar patrones",
            "Crear planes de acción",
            "Fomentar mejora continua"
        ),
        keyConcepts = listOf(
            KeyConcept(
                title = "Start-Stop-Continue",
                description = "Formato simple para retros",
                example = "Start: Code reviews | Stop: feature creep | Continue: standups"
            ),
            KeyConcept(
                title = "Mad-Sad-Glad",
                description = "Formato emocional para team's feelings",
                example = "Qué nos hizo sentir así?"
            ),
            KeyConcept(
                title = "Root Cause Analysis",
                description = "Llegar a la causa real, no síntomas",
                example = "¿Por qué? 5 veces"
            ),
            KeyConcept(
                title = "Action Items",
                description = "Compromisos concretos con owner"
            )
        ),
        bestPractices = listOf(
            BestPractice(
                title = "Retros frecuentes",
                description = "Cada sprint o cada 2 semanas",
                whyItMatters = "Mejora incremental vs giant leaps"
            ),
            BestPractice(
                title = "Todos participan",
                description = "Escuchar a TODOS, incluyendo quiet members",
                whyItMatters = "Mejores ideas vêm de todos"
            ),
            BestPractice(
                title = "Seguimiento",
                description = "Revisar action items en siguiente retro",
               whyItMatters = "Accountability, progreso visible"
            ),
            BestPractice(
                title = "Cultura psicológica segura",
                description = "Feedback honesto es bienvenido",
                whyItMatters = "Mejora real necesita honestidad"
            )
        ),
        tips = listOf(
            "Varía el formato para mantener interés",
            "Foca en lo accionable",
            "Celebra wins, no solo problemas",
            "Involucra a stakeholders selectos",
            "Documenta decisiones y rationale"
        ),
        commonMistakes = listOf(
            CommonMistake(
                mistake = "Sin acciones concretas",
                correctApproach = "Cada issue → action item + owner",
                consequences = "Mismas issues próximo sprint"
            ),
            CommonMistake(
                mistake = "Blame game",
                correctApproach = "Focus en proceso, no personas",
                consequences = "Team defensive, no hay aprendizaje"
            ),
            CommonMistake(
                mistake = "No hacer follow-up",
                correctApproach = "Revisar al inicio de siguiente retro",
                consequences = "Actions are forget"
            )
        ),
        furtherReading = listOf(
            ReadingResource(
                title = "Agile Retrospectives",
                url = "https:// Esther Derby and Diana Larsen",
                type = ResourceType.BOOK
            ),
            ReadingResource(
                title = "Fun Retrospective Activities",
                url = "https://www.planscape.info/retrospectives/",
                type = ResourceType.GUIDE
            )
        )
    )

    val PHASE_CONTENTS = mapOf(
        SdlcPhaseId.REQUIREMENTS to requirementsContent,
        SdlcPhaseId.DESIGN to designContent,
        SdlcPhaseId.IMPLEMENTATION to implementationContent,
        SdlcPhaseId.TESTING to testingContent,
        SdlcPhaseId.DEPLOYMENT to deploymentContent,
        SdlcPhaseId.MAINTENANCE to maintenanceContent,
        SdlcPhaseId.RETROSPECTIVE to retrospectiveContent
    )
}