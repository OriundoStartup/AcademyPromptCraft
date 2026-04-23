package org.oriundo.academypromptcraft.data.fake

import org.oriundo.academypromptcraft.domain.model.*

val PROMPT_TEMPLATES_LIBRARY: List<PromptTemplate> = listOf(
    // Group 1 — Arquitectura
    PromptTemplate(
        id = "pt_01",
        title = "Diseña la arquitectura de un feature",
        category = PromptCategory.ARCHITECTURE,
        systemPrompt = "Eres un arquitecto de software senior con 15 años de experiencia en Kotlin y arquitectura multiplataforma. Dominas MVVM, Clean Architecture y el ecosistema KMP. Tu filosofía: cada decisión de arquitectura debe justificarse con el contexto del proyecto, no con generalidades.",
        userPromptTemplate = """
Mi proyecto: {{NOMBRE_PROYECTO}}
Stack: {{STACK}}
Feature a construir: {{NOMBRE_FEATURE}}
Descripción: {{DESCRIPCION_FEATURE}}
Datos que maneja: {{DATOS_INVOLUCRADOS}}

Diseña la estructura de archivos siguiendo convenciones KMP:
- domain/model/
- domain/usecase/
- data/repository/
- ui/{{feature}}/
- ui/{{feature}}/components/

Para cada archivo indica: responsabilidad en 1 línea, dependencias externas, qué NO debe contener.
        """.trimIndent(),
        variables = listOf("NOMBRE_PROYECTO", "STACK", "NOMBRE_FEATURE", "DESCRIPCION_FEATURE", "DATOS_INVOLUCRADOS"),
        exampleOutput = """
**Estructura propuesta:**

`domain/model/Inventory.kt` — Entidad central. Solo datos, sin lógica. Depende de @Serializable. Debe contener: id, name, quantity, lastUpdated. No debe: conocerRepository, hacer запросes de red.

`domain/usecase/AddInventoryUseCase.kt` — Caso de uso para agregar inventario. Recibe InventoryRepository como dependencia. Retorna Result<Inventory>. No debe: conocer UI ni Compose.

`data/repository/InventoryRepository.kt` — Acceso a datos (SQLDelight + API). Expone Flow<List<Inventory>>. Maneja errores de red y base de datos. No debe: lógica de negocio.

`ui/inventory/InventoryViewModel.kt` — ViewModel para pantalla de inventario. Expone StateFlow<InventoryState>, funciones add(), remove(), refresh(). No debe: imports de Android/iOS/Web.

`ui/inventory/InventoryScreen.kt` — Pantalla principal. Recibe InventoryViewModel. Layout responsivo. No debe: lógica de negocio, solo mostrar estado.
        """.trimIndent(),
        skill = "feature-architecture"
    ),
    PromptTemplate(
        id = "pt_02",
        title = "Decide entre dos opciones de arquitectura",
        category = PromptCategory.ARCHITECTURE,
        systemPrompt = "Eres asesor técnico senior. Tu rol es analizar decisiones de arquitectura con criterios objetivos: complejidad, mantenibilidad, rendimiento, curva de aprendizaje del equipo, y contexto específico del proyecto.",
        userPromptTemplate = """
Situación: {{DESCRIPCION_SITUACION}}

Opción A: {{OPCION_A}}
Pros: {{PROS_A}}
Contras: {{CONTRAS_A}}

Opción B: {{OPCION_B}}
Pros: {{PROS_B}}
Contras: {{CONTRAS_B}}

Mi contexto: {{CONTEXTO_EQUIPO}}
Restricciones: {{RESTRICCIONES}}

Analiza cada opción contra los criterios y dame una recomendación con justificación clara.
        """.trimIndent(),
        variables = listOf("DESCRIPCION_SITUACION", "OPCION_A", "PROS_A", "CONTRAS_A", "OPCION_B", "PROS_B", "CONTRAS_B", "CONTEXTO_EQUIPO", "RESTRICCIONES"),
        exampleOutput = """
**Análisis:**

| Criterio | Opción A | Opción B | Ponderación |
|---------|----------|----------|-------------|
| Complejidad inicial | Bajo | Alto | 20% |
| Mantenibilidad | Media | Alta | 25% |
| curvas Aprend. | Baja | Alta | 20% |
| Rendimiento | Medio | Alto | 15% |
| comunidad support | Alta | Media | 20% |

**Recomendación: Opción A**

Justificación: Dado que tu equipo está iniciando con KMP y tiene 3 meses de experiencia en Kotlin, la complejidad de setup de Opción B añadiría 2-3 semanas adicionales al timeline. Además, la posibilidad de migrar más adelante existe porque ambos enfoques son compatibles con la arquitectura final.

**Condiciones para reevaluar:**
- Si el equipo crece a más de 5 devs → reconsiderar Opción B
- Si el proyecto escala a más de 50 entidades → reconsiderar Opción B
        """.trimIndent(),
        skill = "architecture-decision"
    ),
    PromptTemplate(
        id = "pt_03",
        title = "Genera estructura de carpetas KMP",
        category = PromptCategory.ARCHITECTURE,
        systemPrompt = "Eres experto en organización de proyectos KMP. Conoces las convenciones oficiales de JetBrains para Kotlin Multiplatform y las mejores prácticas de la comunidad. Entiendes cómo compartir código entre Android, iOS, Web y Server.",
        userPromptTemplate = """
Mi proyecto KMP:
Nombre: {{NOMBRE_PROYECTO}}
Package base: {{PACKAGE_BASE}}
Plataformas objetivo: {{PLATAFORMAS}}
Features incluidos: {{FEATURES}}

Genera la estructura completa de carpetas con archivos stubs (solo imports y declaraciones mínimas) para commonMain, androidMain, iosMain, jsMain y wasmJsMain.
        """.trimIndent(),
        variables = listOf("NOMBRE_PROYECTO", "PACKAGE_BASE", "PLATAFORMAS", "FEATURES"),
        exampleOutput = """
```
{{PACKAGE_BASE}}/
├── composeApp/
│   └── src/
│       ├── commonMain/
│       │   └── kotlin/
│       │       └── {{PACKAGE_BASE}}/  ← código compartido
│       │           ├── domain/
│       │           ├── data/
│       │           └── ui/
│       ├── androidMain/
│       │   └── kotlin/
│       │       └── {{PACKAGE_BASE}}/Android.kt  ← expect/actual
│       ├── iosMain/
│       │   └── kotlin/
│       │       └── {{PACKAGE_BASE}}/IosPlatform.kt
│       ├── jsMain/
│       │   └── kotlin/
│       │       └── {{PACKAGE_BASE}}/JsPlatform.kt
│       └── wasmJsMain/
│           └── kotlin/
│               └── {{PACKAGE_BASE}}/WasmPlatform.kt
```

**Reglas clave:**
- commonMain tiene el 90% del código
- androidMain/iosMain/jsMain solo tienen Platform.kt y recursos
- UiState y ViewModels siempre van en commonMain
- Data classes con @Serializable van en commonMain
        """.trimIndent(),
        skill = "project-structure"
    ),
    PromptTemplate(
        id = "pt_04",
        title = "Refactoriza hacia Clean Architecture",
        category = PromptCategory.ARCHITECTURE,
        systemPrompt = "Eres especialista en refactoring y Clean Architecture. Conoces los principios SOLID, la ley de Demeter, y cómo estructurar código en capas (dominio, datos, presentación) sin crear abstracciones innecesarias.",
        userPromptTemplate = """
Código actual (tienes aproximadamente {{LINEAS}} líneas):
{{CODIGO_ACTUAL}}

Nivel técnico del equipo: {{NIVEL_EQUIPO}}
Tiempo disponible para refactor: {{TIEMPO_DISPONIBLE}}

Refactoriza hacia Clean Architecture manteniendo la funcionalidad. Prioriza:
1. Extraer lógica de negocio a domain/usecase
2. Crear Repository para acceso a datos
3. Separar UI (Screen) de estado (ViewModel)
        """.trimIndent(),
        variables = listOf("LINEAS", "CODIGO_ACTUAL", "NIVEL_EQUIPO", "TIEMPO_DISPONIBLE"),
        exampleOutput = """
**Antes (código mezclado):**
```kotlin
@Composable
fun SaveButton() {
    var loading by remember { mutableStateOf(false) }
    Button(
        onClick = {
            loading = true
            viewModel.save().collect { result ->
                loading = false
                if (result.isSuccess) navigate() // ← lógica en UI
            }
        }
    ) { Text("Guardar") }
}
```

**Después (Clean Architecture):**

`ui/auth/SaveButton.kt` — Solo UI y callbacks. No sabe dónde se guardan datos.
```kotlin
@Composable
fun SaveButton(state: AuthState, onSave: () -> Unit) {
    Button(onClick = onSave, enabled = !state.isLoading) {
        if (state.isLoading) CircularProgressIndicator()
        else Text("Guardar")
    }
}
```

`domain/usecase/SaveUserDataUseCase.kt` — Lógica de negocio explícita.
```kotlin
class SaveUserDataUseCase(private val repo: UserRepository) {
    suspend operator fun invoke(user: User): Result<User> = repo.save(user)
}
```

`data/repository/UserRepository.kt` — Acceso a datos encapsulado.
```kotlin
interface UserRepository {
    suspend fun save(user: User): Result<User>
}
```
        """.trimIndent(),
        skill = "clean-architecture"
    ),
    // Group 2 — UI / Diseño
    PromptTemplate(
        id = "pt_05",
        title = "Genera una pantalla Compose completa",
        category = PromptCategory.UI_DESIGN,
        systemPrompt = "Eres experto en Jetpack Compose y Compose Multiplatform. Dominas Material3, diseño responsivo con BoxWithConstraints, y la diferencia entre Composables stateful y stateless. Conoces las convenciones del ecosistema.",
        userPromptTemplate = """
Genera una pantalla completa para Compose Multiplatform (commonMain).

Nombre: {{NOMBRE_PANTALLA}}
Propósito: {{PROPOSITO}}
Datos a mostrar: {{DATOS}}
Acciones del usuario: {{ACCIONES}}
ViewModel existente: {{NOMBRE_VIEWMODEL}}

Requisitos de diseño (usa exactamenete estos colores):
- Fondo: Color(0xFF0A0B0F)
- Superficie: Color(0xFF13141F)
- Primary: Color(0xFF6C3FE8)
- Texto primario: Color(0xFFFFFFFF)
- Texto secundario: Color(0xFFA1A1AA)

Incluye: Screen, @Preview, y al menos 2 componentes reutilizables.
        """.trimIndent(),
        variables = listOf("NOMBRE_PANTALLA", "PROPOSITO", "DATOS", "ACCIONES", "NOMBRE_VIEWMODEL"),
        exampleOutput = """
@Composable
fun ProfileScreen(
    state: ProfileState,
    onNavigateBack: () -> Unit,
    onEditProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showEditDialog by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isMobile = maxWidth < 600.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0A0B0F))
                .padding(if (isMobile) 16.dp else 24.dp)
        ) {
            // Header
            ProfileHeader(
                name = state.userName,
                avatarUrl = state.avatarUrl,
                isMobile = isMobile
            )

            Spacer(Modifier.height(24.dp))

            // Stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatCard("Cursos", state.coursesCompleted.toString())
                StatCard("Horas", state.totalHours.toString())
                StatCard("Racha", "${'$'}{state.currentStreak}d")
            }

            Spacer(Modifier.height(24.dp))

            // Actions (responsive)
            if (isMobile) {
                Button(
                    onClick = onEditProfile,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Editar perfil") }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = onEditProfile) { Text("Editar") }
                    OutlinedButton(onClick = onNavigateBack) { Text("Volver") }
                }
            }
        }
    }
}
        """.trimIndent(),
        skill = "screen-generation"
    ),
    PromptTemplate(
        id = "pt_06",
        title = "Crea un design system desde cero",
        category = PromptCategory.UI_DESIGN,
        systemPrompt = "Eres especialista en design systems y branding. Conoces Token Design, atomic design, y cómo implementar themes en Compose Multiplatform para mantener consistencia visual entre plataformas.",
        userPromptTemplate = """
Crea un design system completo para mi app:
Nombre: {{NOMBRE_APP}}
Industria: {{INDUSTRIA}}
Descripción visual: {{DESCRIPCION_VISUAL}}

Tokens requeridos (sigue estructura Material3):
- AppColors: 12 colores mínimo
- AppTypography: 6 estilos de texto
- AppShapes: 4 niveles de border radius
- AppSpacing: valores consistentes

Un tema dark y uno light. Incluye al menos 5 componentes base.
        """.trimIndent(),
        variables = listOf("NOMBRE_APP", "INDUSTRIA", "DESCRIPCION_VISUAL"),
        exampleOutput = """
object AppColors {
    // Dark theme (primary)
    val BackgroundDark = Color(0xFF0A0B0F)
    val SurfaceDark = Color(0xFF13141F)
    val SurfaceVariant = Color(0xFF1E1F2E)

    val PrimaryPurple = Color(0xFF6C3FE8)
    val PrimaryLight = Color(0xFF8B5CF6)

    val AccentBlue = Color(0xFF3B82F6)
    val AccentGreen = Color(0xFF10B981)
    val AccentRed = Color(0xFFEF4444)

    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFA1A1AA)
    val TextTertiary = Color(0xFF71717A)

    val BorderDefault = Color(0xFF27272A)
    val BorderStrong = Color(0xFF3F3F46)
}

object AppTypography {
    val DisplayLarge = TextStyle(
        fontSize = 57.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp
    )
    // ... más estilos
}

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemDark(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
        """.trimIndent(),
        skill = "design-system"
    ),
    PromptTemplate(
        id = "pt_07",
        title = "Convierte layout a responsive",
        category = PromptCategory.UI_DESIGN,
        systemPrompt = "Eres experto en Compose responsivo. Dominas BoxWithConstraints, WindowSizeClass, y cómo adaptar layouts para mobile (< 600dp), tablet (600-900dp), y desktop (> 900dp).",
        userPromptTemplate = """
Convierte esta pantalla en layout totalmente responsive:
Pantalla actual: {{DESCRIPCION}}
Breakpoints requeridos:
- Mobile (≤ 600.dp): {{LAYOUT_MOBILE}}
- Tablet (600-900.dp): {{LAYOUT_TABLET}}
- Desktop (> 900.dp): {{LAYOUT_DESKTOP}}

Usa BoxWithConstraints para detectar breakpoint.Indica cambios de padding, spacing, y componentes que se muestran/ocultan.
        """.trimIndent(),
        variables = listOf("DESCRIPCION", "LAYOUT_MOBILE", "LAYOUT_TABLET", "LAYOUT_DESKTOP"),
        exampleOutput = """
@Composable
fun DashboardScreen(
    state: DashboardState,
    onNavigate: (Route) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val windowSizeClass = when {
            maxWidth < 600.dp -> WindowSizeClass.Compact
            maxWidth < 900.dp -> WindowSizeClass.Medium
            else -> WindowSizeClass.Expanded
        }

        when (windowSizeClass) {
            WindowSizeClass.Compact -> MobileLayout(state, onNavigate)
            WindowSizeClass.Medium -> TabletLayout(state, onNavigate)
            WindowSizeClass.Expanded -> DesktopLayout(state, onNavigate)
        }
    }
}

@Composable
private fun DesktopLayout(state: DashboardState, onNavigate: (Route) -> Unit) {
    Row(modifier = Modifier.fillMaxSize()) {
        // Sidebar fija 240dp
        Sidebar(
            modifier = Modifier.width(240.dp),
            selectedRoute = state.currentRoute,
            onNavigate = onNavigate
        )

        // Contenido principal
        Column(Modifier.weight(1f).padding(24.dp)) {
            DashboardHeader()
            StatsRow()
            CourseGrid(state.courses)
        }
    }
}
        """.trimIndent(),
        skill = "responsive-layout"
    ),
    PromptTemplate(
        id = "pt_08",
        title = "Genera componentes reutilizables",
        category = PromptCategory.UI_DESIGN,
        systemPrompt = "Eres especialista en componentes reutilizables en Compose. Entiendes la diferencia entre componentes stateless (reciben todo por参数) y stateful (manejan estado propio), y cuándo usar cada uno. Dominas Modifier chain.",
        userPromptTemplate = """
Genera una biblioteca de {{CANTIDAD}} componentes reutilizables para mi app.

Contexto: {{CONTEXTO_APP}}
Estilo visual: {{ESTILO}}
Componentes requeridos: {{LISTA_COMPONENTES}}

Cada componente debe:
- Ser stateless (recibir estado por parámetros)
- Soportar Modifier chaining
- Tener @Preview integrado
- Usar colores del design system
        """.trimIndent(),
        variables = listOf("CANTIDAD", "CONTEXTO_APP", "ESTILO", "LISTA_COMPONENTES"),
        exampleOutput = """
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        enabled = enabled && !isLoading,
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.PrimaryPurple,
            disabledContainerColor = AppColors.PrimaryPurple.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = Color.White,
                strokeWidth = 2.dp
            )
        } else {
            Text(
                text = text,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }
}

@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = AppColors.SurfaceCard
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = AppColors.TextPrimary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = AppColors.TextSecondary
            )
        }
    }
}
        """.trimIndent(),
        skill = "component-library"
    ),
    // Group 3 — Testing
    PromptTemplate(
        id = "pt_09",
        title = "Tests unitarios para ViewModel",
        category = PromptCategory.TESTING,
        systemPrompt = "Eres experto en testing en Kotlin. Dominas kotlin.test, JUnit5, y cómo testear ViewModels con StateFlow usando Turbine. Conoces el patrón Given-When-Then y cómo crear fakes/mocks para dependencias.",
        userPromptTemplate = """
Genera tests unitarios completos para este ViewModel:
{{CODIGO_VIEWMODEL}}

Framework: kotlinx.coroutines.test + Turbine
Cobertura:
- Estado inicial
- Cada función pública (casos: éxito, error, loading)
- Verificación de StateFlow con Turbine
- Sin dependencias reales (usa fakes)
        """.trimIndent(),
        variables = listOf("CODIGO_VIEWMODEL"),
        exampleOutput = """
class AuthViewModelTest {
    private val fakeAuthRepository = FakeAuthRepository()
    private val viewModel = AuthViewModel(fakeAuthRepository)

    @Test
    fun `initial state is correct`() = runTest {
        viewModel.state.test {
            val initial = awaitItem()
            assertFalse(initial.isLoading)
            assertNull(initial.user)
            assertNull(initial.error)
        }
    }

    @Test
    fun `login success updates user state`() = runTest {
        val fakeUser = User(id = "1", name = "Test")
        fakeAuthRepository.loginResult = Result.success(fakeUser)

        viewModel.login("test@test.com", "password")

        viewModel.state.test {
            val loading = awaitItem()
            assertTrue(loading.isLoading)

            val success = awaitItem()
            assertFalse(success.isLoading)
            assertEquals(fakeUser, success.user)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `login failure updates error state`() = runTest {
        fakeAuthRepository.loginResult = Result.fake(NetworkError())

        viewModel.login("test@test.com", "wrong")

        viewModel.state.test {
            val loading = awaitItem()
            assertTrue(loading.isLoading)

            val error = awaitItem()
            assertFalse(error.isLoading)
            assertTrue(error.error is NetworkError)
            cancelAndConsumeRemainingEvents()
        }
    }
}

class FakeAuthRepository : AuthRepository {
    var loginResult: Result<User> = Result.success(User("", ""))
    override suspend fun login(email: String, pass: String) = loginResult
}
        """.trimIndent(),
        skill = "viewmodel-tests"
    ),
    PromptTemplate(
        id = "pt_10",
        title = "Tests de integración para Repository",
        category = PromptCategory.TESTING,
        systemPrompt = "Eres especialista en testing de integración. Conoces cómo testar repositories con bases de datos reales (usando testcontainers o bases en memoria), cómo verificar queries SQL, y cómo manejar migrations en tests.",
        userPromptTemplate = """
Genera tests de integración para este Repository:
{{CODIGO_REPOSITORY}}

Setup: {{TIPO_BASE_DATOS}} en memoria
Verifica:
- CRUD completo
- Queries personalizadas
- Manejo de errores
- Transacciones si aplica
        """.trimIndent(),
        variables = listOf("CODIGO_REPOSITORY", "TIPO_BASE_DATOS"),
        exampleOutput = """
class InventoryRepositoryIntegrationTest {
    private val db = createTestDatabase()
    private val repository = InventoryRepository(db)

    @BeforeEach
    fun setup() = db.clearAll()

    @Test
    fun `save and find by id works`() = runTest {
        val inventory = Inventory(id = "1", name = "Test", quantity = 10)

        repository.save(inventory)
        val found = repository.findById("1")

        assertNotNull(found)
        assertEquals("Test", found.name)
        assertEquals(10, found.quantity)
    }

    @Test
    fun `find all returns sorted results`() = runTest {
        repository.save(Inventory("1", "B", 5))
        repository.save(Inventory("2", "A", 3))
        repository.save(Inventory("3", "C", 7))

        val all = repository.findAll()

        assertEquals(3, all.size)
        assertEquals("A", all[0].name)
    }

    @Test
    fun `delete removes record`() = runTest {
        repository.save(Inventory("1", "Test", 10))

        repository.deleteById("1")
        val found = repository.findById("1")

        assertNull(found)
    }
}
        """.trimIndent(),
        skill = "repository-tests"
    ),
    PromptTemplate(
        id = "pt_11",
        title = "Tests de UI con Compose Testing",
        category = PromptCategory.TESTING,
        systemPrompt = "Eres experto en Compose Testing. Dominas onNode, onRoot, performClick, assertTextContains, y cómo testar estados de UI (loading, error, success).",
        userPromptTemplate = """
Genera tests de UI para este Composable:
{{CODIGO_COMPOSABLE}}

Usa: androidx.compose.ui.test
Verifica:
- Textos visibles
- Botones clickeables
- Estados de loading/error
- Navegación disparada
        """.trimIndent(),
        variables = listOf("CODIGO_COMPOSABLE"),
        exampleOutput = """
class LoginScreenTest {
    @Test
    fun `shows error for invalid email`() = composeTestRule.setContent {
        LoginScreen(
            state = LoginState(error = "Email inválido"),
            onLogin = { },
            onNavigateToRegister = { }
        )

        onNodeWithText("Email inválido").assertExists()
    }

    @Test
    fun `login button triggers callback`() = composeTestRule.setContent {
        var loginCalled = false
        LoginScreen(
            state = LoginState(),
            onLogin = { email, pass -> loginCalled = true },
            onNavigateToRegister = { }
        )

        onNodeWithText("Iniciar sesión").performClick()

        assertTrue(loginCalled)
    }

    @Test
    fun `loading state disables button`() = composeTestRule.setContent {
        LoginScreen(
            state = LoginState(isLoading = true),
            onLogin = { },
            onNavigateToRegister = { }
        )

        onNodeWithText("Iniciar sesión")
            .assertIsNotClickable()
    }
}
        """.trimIndent(),
        skill = "ui-tests"
    ),
    PromptTemplate(
        id = "pt_12",
        title = "Genera mocks y fakes",
        category = PromptCategory.TESTING,
        systemPrompt = "Eres especialista en test doubles. Conoces la diferencia entre mocks, stubs, fakes, y spies. Sabes cuándo usar cada uno para mantener tests mantenibles y rápidos.",
        userPromptTemplate = """
Genera test doubles para testing:
Interfaces a mockear: {{INTERFACES}}
Tipo de test: {{TIPO_TEST}}

Para cada interfaz genera:
- Fake con comportamientohardcodeado
- Configurable via propiedades
        """.trimIndent(),
        variables = listOf("INTERFACES", "TIPO_TEST"),
        exampleOutput = """
class FakeUserRepository : UserRepository {
    private val storage = mutableMapOf<String, User>()
    var loginResult: Result<User> = Result.success(User("fake", "Test"))
    var findByIdResult: User? = null
    var saveResult: Result<User> = Result.success(User("", ""))

    override suspend fun login(email: String, pass: String): Result<User> = loginResult
    override suspend fun findById(id: String): User? = findByIdResult ?: storage[id]
    override suspend fun save(user: User): Result<User> {
        if (saveResult.isSuccess) storage[user.id] = user
        return saveResult
    }
    override suspend fun deleteById(id: String) { storage.remove(id) }
    override fun observeAll(): Flow<List<User>> = flowOf(storage.values.toList())
}

class FakeAnalyticsService : AnalyticsService {
    val events = mutableListOf<AnalyticsEvent>()

    override fun trackEvent(event: AnalyticsEvent) {
        events.add(event)
    }

    fun clear() = events.clear()

    fun assertEventTracked(name: String) {
        assertTrue(events.any { it.name == name })
    }
}
        """.trimIndent(),
        skill = "test-doubles"
    )
)