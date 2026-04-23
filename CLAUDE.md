# CLAUDE.md — Academia IA
> Archivo de contexto raíz. El agente DEBE leer este archivo completo antes de ejecutar cualquier tarea.

---

## 1. IDENTIDAD DEL PROYECTO

**Nombre:** Academia IA
**Tipo:** Plataforma educativa para profesionales de negocio que aprenden desarrollo de software con IA
**Stack actual:** Kotlin Multiplatform (KMP) · Jetpack Compose · Compose Multiplatform
**Origen del proyecto:** Kotlin Multiplatform Wizard

---

## 2. REGLAS ABSOLUTAS DEL AGENTE

### 🔴 PROHIBIDO — El agente NUNCA debe:
- Crear archivos fuera de las rutas especificadas o sin verificar estructura
- Instalar dependencias sin aprobación explícita
- Modificar archivos sin leer su contenido completo primero
- Asumir que una librería está disponible sin verificar build.gradle.kts
- Usar `Any` en Kotlin — siempre tipar correctamente
- Usar `println` en código de producción — usar logger

### 🟢 OBLIGATORIO — El agente SIEMPRE debe:
- Verificar estructura de carpetas antes de crear archivos
- Confirmar cada archivo creado con su ruta relativa desde root
- Reportar qué hizo, qué NO hizo y por qué al final de cada tarea
- Respetar el sistema de diseño definido

---

## 3. ESTRUCTURA DE CARPETAS AUTORIZADA

```
AcademyPromptCraft/           ← Root del proyecto KMP
├── build.gradle.kts        ← Plugins a nivel de proyecto
├── settings.gradle.kts
├── composeApp/             ← Módulo principal KMP
│   ├── build.gradle.kts    ← Targets: Android, iOS, JS, WasmJs
│   └── src/
│       ├── commonMain/    ← Código compartido (Compose UI)
│       ├── androidMain/   ← Android específico
│       ├── iosMain/      ← iOS específico
│       ├── jsMain/       ← JS específico
│       └── wasmJsMain/   ← WasmJs específico
├── iosApp/                ← App iOS native (Xcode)
└── gradle/               ← Wrapper
```

---

## 4. SISTEMA DE DISEÑO

### Colores (Dark theme)
```kotlin
val Color.background = Color(0xFF0D0E14)  // negro profundo
val Color.surface = Color(0xFF13141F)    // cards
val Color.primary = Color(0xFF6B4EFF)     // violeta
val Color.accentBlue = Color(0xFF4D9FFF)   // azul
val Color.textPrimary = Color(0xFFEEEAF8)   // blanco cálido
val Color.textMuted = Color(0xFF8884A0) // texto secundario
```

### Componentes Base (Material3)
- Botón primario: `Button` con `containerColor = primary`
- Botón secundario: `OutlinedButton`
- Card: `Card` con `containerColor = surface`
- Scaffold: `Scaffold` con `containerColor = background`

---

## 5. CONVENCIONES DE CÓDIGO

### Archivos Kotlin
| Tipo | Convención | Ejemplo |
|------|-----------|---------|
| ViewModel | `NombreViewModel` | `HomeViewModel` |
| Screen/UI | `NombreScreen` | `HomeScreen` |
| Componente | `NombreComponente` | `ModuleCard` |
| Estado | `UiState` data class | `HomeUiState` |

### Estructura de un Screen
```kotlin
// 1. Paquetes
package org.oriundo.academypromptcraft.screens.home

// 2. Imports de Compose y dependencias
import androidx.compose.foundation.layout.*

// 3. Data classes de estado
data class HomeUiState(
    val modules: List<Module> = emptyList(),
    val isLoading: Boolean = false
)

// 4. ViewModel (si aplica)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) { ... }

// 5. Componentes helper
@Composable
private fun ModuleCard(...) { ... }
```

---

## 6. DEPENDENCIAS APROBADAS

El agente puede usar estas dependencias sin pedir aprobación:

```kotlin
// libs.versions.toml
compose-multiplatform = "1.10.3"
kotlin = "2.3.20"
material3 = "1.10.0-alpha05"
androidx-lifecycle = "2.10.0"
```

Para usar nuevas依赖encias → pedir aprobación explícita.

---

## 7. LO QUE ESTE PROYECTO NO ES

- ❌ No hay backend propio aún
- ❌ No hay autenticación aún
- ❌ No hay base de datos aún
- ❌ No usar librerías de UI externas (shadcn, MUI, Chakra)

---

## 8. GLOSARIO

| Término | Significado |
|---------|-------------|
| Módulo | Una unidad de aprendizaje Unity |
| KMP | Kotlin Multiplatform |
| Compose Multiplatform | UI toolkit para múltiples plataformas |