package org.oriundo.academypromptcraft.data.fake.sdlc

import org.oriundo.academypromptcraft.domain.model.sdlc.*

object SdlcContent {

    private val requirementsChallenges = listOf(
        SdlcChallenge(
            id = "req_1",
            type = ChallengeType.DECISION,
            title = "Definir alcance del proyecto",
            scenario = "El stakeholder quiere una app con todas las funciones de Uber + WhatsApp + Instagram. Tienes 2 meses. ¿Qué haces?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Aceptar todo el alcance y crear un MVP gigante",
                    isCorrect = false,
                    consequenceText = "El equipo colapsa, no se cumple el deadline y la calidad suffers.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Negociar un alcance reducida ypriorizar features",
                    isCorrect = true,
                    consequenceText = "El equipo se enfoca en lo esenciales. MVP listo a tiempo.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Decir que sí pero hacer menos en secreto",
                    isCorrect = false,
                    consequenceText = "Surgen conflictos al mostrar avances parciales.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Alcance definido",
                description = "Focus en core features: auth, feed, messaging básico.",
                projectHealthDelta = 10,
                timelineImpact = "Timeline realista establecido.",
                learnNote = "La negociación de alcance es crítica para proyectos exitosos."
            ),
            hint = "Piensa en qué puede entrega el equipo en 2 meses.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "req_2",
            type = ChallengeType.DECISION,
            title = "Identificar usuarios clave",
            scenario = "Necesitas definir quién usará la app. ¿A quién priorizas primero?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Todos los usuarios simultáneamente",
                    isCorrect = false,
                    consequenceText = "Producto genérico que no satisface a nadie.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Definir user personas principales",
                    isCorrect = true,
                    consequenceText = "Producto enfocado y útil para usuarios clave.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Dejar que el equipo defina sin input",
                    isCorrect = false,
                    consequenceText = "Falta foco y dirección clara.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "User personas definidas",
                description = "Profesional tech, Estudiante, Manager.",
                projectHealthDelta = 5,
                timelineImpact = "User research starts.",
                learnNote = "Conoce a tu usuario antes de construir."
            ),
            hint = "Divide y conquistar.",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "req_3",
            type = ChallengeType.DECISION,
            title = "Priorizar features del MVP",
            scenario = "Tienes 15 features REQUESTADAS pero solo caben 5 en el MVP. ¿Cuál eliminas primero?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Eliminar las que son 'nice to have'",
                    isCorrect = true,
                    consequenceText = "MVP enfocado en valor real.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Eliminar las de menor esfuerzo técnico",
                    isCorrect = false,
                    consequenceText = "MVP sin diferenciadores.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "No eliminar, hacer overtime",
                    isCorrect = false,
                    consequenceText = "Equipo quemado, deadline fallido.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "MVP priorizado",
                description = "5 core features definidas.",
                projectHealthDelta = 10,
                timelineImpact = "Scope clear.",
                learnNote = "Menos es más en un MVP."
            ),
            hint = "¿Qué genera valor inmediato?",
            xpReward = 40
        )
    )

    private val designChallenges = listOf(
        SdlcChallenge(
            id = "des_1",
            type = ChallengeType.DECISION,
            title = "Elegir arquitectura",
            scenario = "Necesitas diseñar la arquitectura de la app. ¿Qué enfoque tomar?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Todo en un monolayerith para simplificar",
                    isCorrect = false,
                    consequenceText = "El código se vuelve inmanejable. Hard de mantener.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Arquitectura limpia con capas y módulos",
                    isCorrect = true,
                    consequenceText = "Código mantenible y escalable.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Copiar arquitectura de otro proyecto",
                    isCorrect = false,
                    consequenceText = "Tidak cocok untuk needs específico.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Arquitectura definida",
                description = "Clean Architecture con MVVM chosen.",
                projectHealthDelta = 10,
                timelineImpact = "Structure jelas untuk implementation.",
                learnNote = "Good architecture saves time later."
            ),
            hint = "Consider maintainability and scalability.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "des_2",
            type = ChallengeType.DECISION,
            title = "Diseñar sistema de datos",
            scenario = "La app necesita guardar datos offline y sincronizar. ¿Qué base de datos usas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Solo Firebase para todo",
                    isCorrect = false,
                    consequenceText = "Dependencia externa, problemas sin internet.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Room + Firebase para sync",
                    isCorrect = true,
                    consequenceText = "Offline first, sync después.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Solo API REST",
                    isCorrect = false,
                    consequenceText = "Sin offline,用户体验 poor.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Data layer definido",
                description = "Room local + Firebase sync.",
                projectHealthDelta = 5,
                timelineImpact = "Data strategy clear.",
                learnNote = "Offline first es clave para mobile."
            ),
            hint = "¿Qué pasa sin internet?",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "des_3",
            type = ChallengeType.DECISION,
            title = "UX para onboarding",
            scenario = "El onboarding tiene 8 pantallas. ¿Qué haces?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Mantenerlas todas, es importante",
                    isCorrect = false,
                    consequenceText = "40% usuarios abandonan onboarding.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Reducir a 3 pantallas clave",
                    isCorrect = true,
                    consequenceText = "Onboarding fluido, más retention.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Eliminar onboarding, que exploren",
                    isCorrect = false,
                    consequenceText = "Usuarios perdidos sin saber usar app.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Onboarding optimizado",
                description = "3 pantallas: welcome, permissions, first action.",
                projectHealthDelta = 10,
                timelineImpact = "UX flow simplified.",
                learnNote = "Menos = Más en onboarding."
            ),
            hint = "¿Cuál es la acción más importante?",
            xpReward = 40
        )
    )

    private val implementationChallenges = listOf(
        SdlcChallenge(
            id = "imp_1",
            type = ChallengeType.DECISION,
            title = "Manejar legacy code",
            scenario = "Encontraste un módulo con código spaghettii de 2000 líneas sin tests. ¿Qué haces?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Reescribir todo desde cero",
                    isCorrect = false,
                    consequenceText = "Perde waktu dan bisa introduce bugs baru.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Agregar tests gradualmentey refactorizar",
                    isCorrect = true,
                    consequenceText = "Mejor control, risiko minimal.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Dejar como está y agregar más código",
                    isCorrect = false,
                    consequenceText = "Technical debt growing.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Código mejoras",
                description = "Tests written, module refactored.",
                projectHealthDelta = 5,
                timelineImpact = "Improvement visible.",
                learnNote = "Refactoring harus incremental."
            ),
            hint = "Evaluate before rewrite.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "imp_2",
            type = ChallengeType.DECISION,
            title = "Sprint planning realista",
            scenario = "El equipo puede hacer 40 story points/sprint. El PO quiere 60. ¿Qué haces?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Aceptar 60 para complacer al PO",
                    isCorrect = false,
                    consequenceText = "Equipo quemado, calidad cae.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Negociar y mostrar data histórica",
                    isCorrect = true,
                    consequenceText = "Sprint sostenible, equipo feliz.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Aceptar pero con feature cuts",
                    isCorrect = false,
                    consequenceText = "Scope creep tácito.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Sprint capacity definido",
                description = "40 points/sprint, buffer para imprevistos.",
                projectHealthDelta = 5,
                timelineImpact = "Planning basado en data.",
                learnNote = "Data > opinión en planning."
            ),
            hint = "Muestra velocity histórico.",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "imp_3",
            type = ChallengeType.DECISION,
            title = "Code review estricto",
            scenario = "Un teammate hace PR con código funcional pero smell. ¿Apruebas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Aprobar, funciona total",
                    isCorrect = false,
                    consequenceText = "Tech debt acumulado.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Request changes con feedback claro",
                    isCorrect = true,
                    consequenceText = "Código limpio, equipo mejora.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Aprobar y arreglar después",
                    isCorrect = false,
                    consequenceText = "'Después' nunca llega.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Código quality maintained",
                description = "Standards enforceados en PR.",
                projectHealthDelta = 10,
                timelineImpact = "Codebase healthy.",
                learnNote = "Calidad es responsabilidad shared."
            ),
            hint = "¿Quién paga el technical debt?",
            xpReward = 40
        )
    )

    private val testingChallenges = listOf(
        SdlcChallenge(
            id = "test_1",
            type = ChallengeType.DECISION,
            title = "Encontraste un bug crítico",
            scenario = "Es 1 día antes del release. Encontraste un bug que afecta 5% de usuarios. ¿Qué haces?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Hacer hotfix y lanzar igual",
                    isCorrect = false,
                    consequenceText = "Risiko regression tinggi.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Postponer release 1 semana",
                    isCorrect = true,
                    consequenceText = "Bug fixed, quality maintained.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Ignorar y lançar de todos modos",
                    isCorrect = false,
                    consequenceText = "User complaints, bad reviews.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.WARNING,
                title = "Release delayed",
                description = "1 semana para fix completo.",
                projectHealthDelta = -5,
                timelineImpact = "Timeline adjustment needed.",
                learnNote = "Quality over schedule."
            ),
            hint = "Consider user impact first.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "test_2",
            type = ChallengeType.DECISION,
            title = "Cobertura de tests",
            scenario = "Código Coverage está en 20%. ¿Cuántos tests agregar?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Llegar al 80% coverage",
                    isCorrect = true,
                    consequenceText = "Balance entre coverage y tiempo.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "100% coverage a toda costa",
                    isCorrect = false,
                    consequenceText = "Tiempo excesivo, diminishing returns.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Mantener 20%, focus en features",
                    isCorrect = false,
                    consequenceText = "Risk de regresiones alto.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Test coverage optimizado",
                description = "80% coverage, focus en business logic.",
                projectHealthDelta = 5,
                timelineImpact = "Quality strategy clear.",
                learnNote = "Coverage no lo es todo."
            ),
            hint = "¿Qué代码 es crítica?",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "test_3",
            type = ChallengeType.DECISION,
            title = "QA automation vs manual",
            scenario = "Tienes 100 horas de QA. ¿Cómo las usas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Todo manual para coverage completa",
                    isCorrect = false,
                    consequenceText = "No scalea, mismo effort por cada release.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "70% automation, 30% manual",
                    isCorrect = true,
                    consequenceText = "Coversión rápida, testing enfocada.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Solo automation, no manual",
                    isCorrect = false,
                    consequenceText = " UX issues no detectadas.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "QA strategy balanceado",
                description = "E2E + integration tests, manual exploratory.",
                projectHealthDelta = 10,
                timelineImpact = "Testing eficiente.",
                learnNote = "Automation + human insight."
            ),
            hint = "Qué se prêtea a automation?",
            xpReward = 40
        )
    )

private val deploymentChallenges = listOf(
        SdlcChallenge(
            id = "dep_1",
            type = ChallengeType.DECISION,
            title = "Elegir estrategia de deployment",
            scenario = "Es hora de desplegar a producción. ¿Qué estrategia usas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Todo de una vez (big bang)",
                    isCorrect = false,
                    consequenceText = "Si hay problema, todos affected.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Canary deployment gradual",
                    isCorrect = true,
                    consequenceText = "Rollback fácil si hay issue.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Deploy solo cuando todo perfecto",
                    isCorrect = false,
                    consequenceText = "Nunca se deploya.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Deployment exitoso",
                description = "Canary 10% → 50% → 100%.",
                projectHealthDelta = 10,
                timelineImpact = "App live in production.",
                learnNote = "Gradual rollout reduces risk."
            ),
            hint = "Think about rollback strategy.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "dep_2",
            type = ChallengeType.DECISION,
            title = "Configurar CI/CD pipeline",
            scenario = "El deploy toma 2 horas manualmente. ¿Qué automatizas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Todo: build, test, deploy",
                    isCorrect = true,
                    consequenceText = "Deploy en minutos, no horas.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Solo build, deploy manual",
                    isCorrect = false,
                    consequenceText = "Aún consume tiempo.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Mantener manual, es más seguro",
                    isCorrect = false,
                    consequenceText = "Error prone, lento.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "CI/CD automatizado",
                description = "Git push → production en 10 min.",
                projectHealthDelta = 10,
                timelineImpact = "Iteration speed increased.",
                learnNote = "Automation es inversión, no gasto."
            ),
            hint = "¿Qué es repetitivo?",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "dep_3",
            type = ChallengeType.DECISION,
            title = "Monitoreo en producción",
            scenario = "La app está live. ¿Qué metric monitorascas primero?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Crash-free users + ANR rate",
                    isCorrect = true,
                    consequenceText = "Salud real del usuario.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Server response time",
                    isCorrect = false,
                    consequenceText = "Performance backend.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Revenue y conversiones",
                    isCorrect = false,
                    consequenceText = "Depende de otras métricas.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Dashboards configurados",
                description = "Crash-free, latency, retention.",
                projectHealthDelta = 5,
                timelineImpact = "Visibility to health.",
                learnNote = "Mide lo que importa."
            ),
            hint = "¿Qué afecta usuarios?",
            xpReward = 40
        )
    )

    private val maintenanceChallenges = listOf(
        SdlcChallenge(
            id = "maint_1",
            type = ChallengeType.DECISION,
            title = "Manejar technical debt",
            scenario = "El código tiene Technical debt acumulado. ¿Cómo lo manejas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Ignorarlo, focus en nuevas features",
                    isCorrect = false,
                    consequenceText = "Velocity decreases over time.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Dedicar 20% del sprint a debt",
                    isCorrect = true,
                    consequenceText = "Balance entre features y maintenance.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Hacer un hackathon trimestral",
                    isCorrect = false,
                    consequenceText = "Tidak cukup frequent.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Technical debt managed",
                description = "20% sprint allocated to improvements.",
                projectHealthDelta = 5,
                timelineImpact = "Velocity stabilized.",
                learnNote = "Technical debt is real - manage it."
            ),
            hint = "Balance speed and quality.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "maint_2",
            type = ChallengeType.DECISION,
            title = "Priorizar feature requests",
            scenario = "Tienes 50 feature requests. ¿Cómo priorizas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Voto de usuarios más impacto",
                    isCorrect = true,
                    consequenceText = "Features con mayor valor.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Lo más fácil primero",
                    isCorrect = false,
                    consequenceText = "Poco impacto en usuarios.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Lo que el CEO quiere",
                    isCorrect = false,
                    consequenceText = "Desalineado del usuario.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Feature roadmap priorizado",
                description = "用户的 voz включен.",
                projectHealthDelta = 10,
                timelineImpact = "Roadmap basado en value.",
                learnNote = "Involucra a usuarios."
            ),
            hint = "¿Quién usa el producto?",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "maint_3",
            type = ChallengeType.DECISION,
            title = "Manejar downtime",
            scenario = "La app tuvo 2 horas de downtime. Usuarios furiosos. ¿Qué comunicas?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Comunicado transparente con timeline",
                    isCorrect = true,
                    consequenceText = "Confianza mantenida.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Descartar culpa a 'terceros'",
                    isCorrect = false,
                    consequenceText = "Users feel ignored.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "No decir nada, esperar",
                    isCorrect = false,
                    consequenceText = "Rumores y frustración.",
                    consequenceType = ConsequenceType.CRITICAL_FAIL
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Crisis communication handled",
                description = "Updates cada 30 min, credit given.",
                projectHealthDelta = 5,
                timelineImpact = "Trust preserved.",
                learnNote = "Transparencia construye confianza."
            ),
            hint = "¿Cuánto sabes y cuándo lo supiste?",
            xpReward = 40
        )
    )

    private val retrospectiveChallenges = listOf(
        SdlcChallenge(
            id = "retro_1",
            type = ChallengeType.DECISION,
            title = "Lecciones aprendidas",
            scenario = "Project finished. ¿Qué mejorar para el next project?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Documentar todo y compartir con equipo",
                    isCorrect = true,
                    consequenceText = "Knowledge transfer successful.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Move on, forget about it",
                    isCorrect = false,
                    consequenceText = "Same mistakes repeat.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Solo celebrar el éxito",
                    isCorrect = false,
                    consequenceText = "Missed learning opportunity.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Project closed",
                description = "Lessons learned documented, team aligned.",
                projectHealthDelta = 5,
                timelineImpact = "Project complete.",
                learnNote = "Retrospective drives improvement."
            ),
            hint = "Learning never stops.",
            xpReward = 50
        ),
        SdlcChallenge(
            id = "retro_2",
            type = ChallengeType.DECISION,
            title = "Celebrar logros del equipo",
            scenario = "El proyecto fue difícil. ¿Cómo riconoces al equipo?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Team lunch + shoutouts públicos",
                    isCorrect = true,
                    consequenceText = "Moral boost, retention.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Solo email de 'buen trabajo'",
                    isCorrect = false,
                    consequenceText = "Se siente vacío.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "No celebrar hasta próximo proyecto",
                    isCorrect = false,
                    consequenceText = "Burnout, disengagement.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Team recognized",
                description = "Recognition shared publicly.",
                projectHealthDelta = 5,
                timelineImpact = "Team motivated.",
                learnNote = "Celebrar es parte del proceso."
            ),
            hint = "¿Quién hizo diferencia?",
            xpReward = 30
        ),
        SdlcChallenge(
            id = "retro_3",
            type = ChallengeType.DECISION,
            title = "Planificar siguiente iteración",
            scenario = "El proyecto tuvo issues. ¿Qué cambias para next sprint?",
            options = listOf(
                ChallengeOption(
                    id = "opt_a",
                    text = "Planning más largo + tech debt time",
                    isCorrect = true,
                    consequenceText = "Sprints más predecibles.",
                    consequenceType = ConsequenceType.SUCCESS
                ),
                ChallengeOption(
                    id = "opt_b",
                    text = "Más horas de trabajo",
                    isCorrect = false,
                    consequenceText = "Más burnout, same issues.",
                    consequenceType = ConsequenceType.WARNING
                ),
                ChallengeOption(
                    id = "opt_c",
                    text = "Same approach, diferente resultado",
                    isCorrect = false,
                    consequenceText = "Same patterns, same failures.",
                    consequenceType = ConsequenceType.WARNING
                )
            ),
            consequence = ChallengeConsequence(
                type = ConsequenceType.SUCCESS,
                title = "Process improved",
                description = "Better planning, dedicated debt time.",
                projectHealthDelta = 10,
                timelineImpact = "Next iteration stronger.",
                learnNote = "Change the process, not just effort."
            ),
            hint = "¿Qué falló en el proceso?",
            xpReward = 40
        )
    )

    private fun createPromptExercise(phaseId: SdlcPhaseId): SdlcPromptExercise {
        return SdlcPromptExercise(
            phaseId = phaseId,
            title = "Prompt Lab: ${phaseId.name}",
            scenario = "Proyecto: InventaApp - Tech EdTech",
            objective = "Crear un prompt efectivo para la fase de ${phaseId.name}",
            templateBase = "Eres un developer. [variable]",
            variables = listOf("contexto", "objetivo", "restricciones"),
            evaluationCriteria = listOf("Claridad", "Completitud", "Ejecutabilidad"),
            exampleSolution = "Eres un Senior Dev...",
            skill = phaseId.name.lowercase()
        )
    }

    val REQUIREMENTS_PHASE = SdlcPhase(
        id = SdlcPhaseId.REQUIREMENTS,
        order = 1,
        title = "Requirements",
        subtitle = " Análisis y alcance",
        description = "Definir qué vamos a construir y para quién.",
        icon = "📋",
        accentColor = 0xFF6366F1,
        challenges = requirementsChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.REQUIREMENTS),
        completionCriteria = listOf(
            "User stories definidas",
            " scope negociado"
        )
    )

    val DESIGN_PHASE = SdlcPhase(
        id = SdlcPhaseId.DESIGN,
        order = 2,
        title = "Design",
        subtitle = " Arquitectura y UX",
        description = "Diseñar la estructura y experiencia de usuario.",
        icon = "🎨",
        accentColor = 0xFFEC4899,
        challenges = designChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.DESIGN),
        completionCriteria = listOf(
            "Arquitectura definida",
            " wireframes creada"
        )
    )

    val IMPLEMENTATION_PHASE = SdlcPhase(
        id = SdlcPhaseId.IMPLEMENTATION,
        order = 3,
        title = "Implementation",
        subtitle = " Desarrollo",
        description = "Escribir el código de la aplicación.",
        icon = "💻",
        accentColor = 0xFF10B981,
        challenges = implementationChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.IMPLEMENTATION),
        completionCriteria = listOf(
            "Features implementadas",
            " Code review passed"
        )
    )

    val TESTING_PHASE = SdlcPhase(
        id = SdlcPhaseId.TESTING,
        order = 4,
        title = "Testing",
        subtitle = " QA y validación",
        description = "Verificar que tudo funciona correctamente.",
        icon = "🧪",
        accentColor = 0xFFF59E0B,
        challenges = testingChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.TESTING),
        completionCriteria = listOf(
            "Tests passed",
            "Bug fixes completados"
        )
    )

    val DEPLOYMENT_PHASE = SdlcPhase(
        id = SdlcPhaseId.DEPLOYMENT,
        order = 5,
        title = "Deployment",
        subtitle = " Lanzamiento",
        description = "Desplegar a producción.",
        icon = "🚀",
        accentColor = 0xFF3B82F6,
        challenges = deploymentChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.DEPLOYMENT),
        completionCriteria = listOf(
            "App en producción",
            "监控系统 ativa"
        )
    )

    val MAINTENANCE_PHASE = SdlcPhase(
        id = SdlcPhaseId.MAINTENANCE,
        order = 6,
        title = "Maintenance",
        subtitle = " Soporte",
        description = "Mantener y mejorar la aplicación.",
        icon = "🔧",
        accentColor = 0xFF8B5CF6,
        challenges = maintenanceChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.MAINTENANCE),
        completionCriteria = listOf(
            "Issues resueltos",
            " Performance optimized"
        )
    )

    val RETROSPECTIVE_PHASE = SdlcPhase(
        id = SdlcPhaseId.RETROSPECTIVE,
        order = 7,
        title = "Retrospective",
        subtitle = " Mejora continua",
        description = "Reflectir y mejorar para el próximo proyecto.",
        icon = "📝",
        accentColor = 0xFF14B8A6,
        challenges = retrospectiveChallenges,
        promptLabExercise = createPromptExercise(SdlcPhaseId.RETROSPECTIVE),
        completionCriteria = listOf(
            "Lessons learned documentadas",
            " Plan de mejora created"
        )
    )

    val SDLC_PROJECT = SdlcProject(
        id = "project_1",
        name = "InventaApp",
        description = "Plataforma educativa de tecnología para profesionales",
        industry = "EdTech",
        stack = "Kotlin Multiplatform + Compose",
        teamSize = 5,
        budgetLabel = "$50K",
        phases = listOf(
            REQUIREMENTS_PHASE,
            DESIGN_PHASE,
            IMPLEMENTATION_PHASE,
            TESTING_PHASE,
            DEPLOYMENT_PHASE,
            MAINTENANCE_PHASE,
            RETROSPECTIVE_PHASE
        ),
        currentPhaseIndex = 0,
        projectHealth = 100,
        totalXp = 0
    )
}