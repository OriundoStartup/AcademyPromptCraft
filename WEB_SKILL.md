---
name: academy-compose-web
description: Skill para construir el módulo web de AcademyPromptCraft usando Compose Multiplatform (jsMain/wasmJsMain/commonMain). Usar SIEMPRE que se pida crear pantallas, componentes o navegación para el target web. Incluye reglas de arquitectura CMP, sistema de diseño y protocolo anti-alucinación.
---

# WEB_SKILL — Compose Multiplatform Web · AcademyPromptCraft

> Leer completo antes de escribir una sola línea de código.

---

## PROTOCOLO DE INICIO OBLIGATORIO

Ejecutar en orden y reportar cada output antes de continuar:

```bash
# 1. Verificar estructura real del sourceSet web
ls composeApp/src/commonMain/kotlin/org/oriundo/academypromptcraft/
ls composeApp/src/jsMain/kotlin/
ls composeApp/src/wasmJsMain/kotlin/
ls composeApp/src/webMain/

# 2. Leer el build.gradle.kts para ver dependencias reales
cat composeApp/build.gradle.kts

# 3. Ver qué pantallas/componentes ya existen en commonMain
find composeApp/src/commonMain -name "*.kt" | head -30
```

> Si algún directorio no existe → reportar y esperar instrucción. No crearlo solo.

---

## ARQUITECTURA DEL MÓDULO WEB

### Dónde vive cada pieza

```
composeApp/src/
│
├── commonMain/kotlin/org/oriundo/academypromptcraft/
│   ├── App.kt                    ← Composable raíz, punto de entrada
│   ├── navigation/
│   │   └── AppNavigation.kt      ← NavHost con todas las rutas
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt     ← Landing page
│   │   │   ├── CoursesScreen.kt  ← Catálogo de módulos
│   │   │   └── PromptStudioScreen.kt
│   │   ├── components/
│   │   │   ├── Navbar.kt
│   │   │   ├── ModuleCard.kt
│   │   │   ├── HeroSection.kt
│   │   │   └── PromptStudioPreview.kt
│   │   └── theme/
│   │       ├── Color.kt          ← Paleta de colores
│   │       ├── Type.kt           ← Tipografía
│   │       └── Theme.kt          ← MaterialTheme wrapper
│   ├── model/
│   │   └── Module.kt             ← Data classes
│   └── data/
│       └── mock/
│           └── MockData.kt       ← Datos ficticios
│
├── jsMain/kotlin/                ← SOLO si necesita APIs de JS
│   └── main.kt                   ← Entry point para JS target
│
└── wasmJsMain/kotlin/            ← SOLO si necesita APIs de Wasm
    └── main.kt                   ← Entry point para Wasm target
```

---

## PROCESO DE CREACIÓN DE COMPOSABLE

### Paso 1 — Definir el contrato
```kotlin
// Antes de escribir el composable, definir:
// - ¿Qué datos recibe? → parámetros
// - ¿Qué acciones emite? → lambdas de callback
// - ¿Tiene estado propio o es stateless?
```

### Paso 2 — Estructura estándar
```kotlin
// commonMain/kotlin/org/oriundo/academypromptcraft/ui/components/ModuleCard.kt

package org.oriundo.academypromptcraft.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ModuleCard(
    number: String,
    title: String,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier   // siempre el último parámetro no-lambda
) {
    // implementación
}
```

### Paso 3 — Checklist antes de guardar
- [ ] ¿El archivo está en `commonMain/` (no en jsMain/wasmJsMain)?
- [ ] ¿`modifier: Modifier = Modifier` es el último parámetro?
- [ ] ¿Los colores vienen del Theme, no hardcodeados?
- [ ] ¿No hay imports de APIs de plataforma (android.*, UIKit.*)?
- [ ] ¿El nombre del archivo coincide con el Composable principal?

---

## SISTEMA DE COLORES EN COMPOSE

### Color.kt — definición
```kotlin
// commonMain/kotlin/org/oriundo/academypromptcraft/ui/theme/Color.kt
import androidx.compose.ui.graphics.Color

// Paleta Academia IA (referencia: Bendita IA)
val ColorBg           = Color(0xFF0D0E14)
val ColorSurface      = Color(0xFF13141F)
val ColorSurface2     = Color(0xFF1A1D2E)
val ColorPrimary      = Color(0xFF6B4EFF)
val ColorPrimaryHover = Color(0xFF8B6FFF)
val ColorAccent       = Color(0xFF4D9FFF)
val ColorText         = Color(0xFFEEEAF8)
val ColorMuted        = Color(0xFF8884A0)
val ColorBorder       = Color(0x14FFFFFF)  // white 8%
val ColorBorderHover  = Color(0x33FFFFFF)  // white 20%
```

### Uso correcto en Composables
```kotlin
// ✅ CORRECTO — usar colores del theme
Box(modifier = Modifier.background(MaterialTheme.colorScheme.surface))
Text(text = title, color = MaterialTheme.colorScheme.onSurface)

// ✅ ACEPTABLE — usar constantes del Color.kt
Box(modifier = Modifier.background(ColorSurface))

// ❌ PROHIBIDO — hardcodear hex
Box(modifier = Modifier.background(Color(0xFF13141F)))  // sin nombre = ilegible
Text(text = title, color = Color.White)                 // incorrecto
```

### Gradient text en títulos hero
```kotlin
import androidx.compose.ui.graphics.Brush

val gradientBrush = Brush.horizontalGradient(
    colors = listOf(ColorAccent, ColorPrimary)
)

Text(
    text = "Aprende a construir software de verdad",
    style = MaterialTheme.typography.displayLarge.copy(
        brush = gradientBrush
    )
)
```

---

## PANTALLAS A CREAR

### HomeScreen — `ui/screens/HomeScreen.kt`

Secciones en orden:
```
1. Navbar()
2. HeroSection()        ← badge + título gradient + subtítulo + 2 botones + glow
3. ModulesSection()     ← LazyVerticalGrid con ModuleCard × 6
4. PromptStudioPreview()← terminal simulado
5. CTASection()         ← "¿Listo para construir?" + botones
6. Footer()
```

### CoursesScreen — `ui/screens/CoursesScreen.kt`
```
1. Navbar()
2. Header de página
3. LazyVerticalGrid de módulos (datos de MockData.kt)
4. Footer()
```

### PromptStudioScreen — `ui/screens/PromptStudioScreen.kt`
```
1. Navbar()
2. Explicación del Prompt Studio
3. Formulario: stack + patrón + tarea (TextField × 3)
4. Output simulado del prompt generado (texto estático por ahora)
5. Footer()
```

---

## DATOS MOCK

```kotlin
// commonMain/kotlin/org/oriundo/academypromptcraft/data/mock/MockData.kt

package org.oriundo.academypromptcraft.data.mock

data class Module(
    val id: String,
    val number: String,
    val title: String,
    val description: String,
    val category: String,
    val duration: String,
    val level: String
)

val mockModules = listOf(
    Module("mod-01", "01", "Fundamentos reales",
        "MVC, MVVM, Clean Architecture en contexto real", "fundamentos", "3 semanas", "básico"),
    Module("mod-02", "02", "Prompt Engineering",
        "Diseña instrucciones que controlan tu proyecto con IA", "ia", "4 semanas", "intermedio"),
    Module("mod-03", "03", "Ciclo de desarrollo",
        "Desde el concepto hasta producción", "desarrollo", "5 semanas", "intermedio"),
    Module("mod-04", "04", "Tu proyecto real",
        "Construyes tu propia app desde el primer día", "desarrollo", "8 semanas", "intermedio"),
    Module("mod-05", "05", "Skills profesionales",
        "Git, code review, debugging, documentación", "fundamentos", "3 semanas", "básico"),
    Module("mod-06", "06", "Deploy & producción",
        "Vercel, Play Store, App Store — lanzar lo que construiste", "produccion", "2 semanas", "avanzado")
)
```

---

## TAREAS AUTORIZADAS

| Tarea | Dónde |
|-------|-------|
| Crear pantallas | `commonMain/.../ui/screens/` |
| Crear componentes | `commonMain/.../ui/components/` |
| Crear tema visual | `commonMain/.../ui/theme/` |
| Crear modelos | `commonMain/.../model/` |
| Crear datos mock | `commonMain/.../data/mock/` |
| Configurar navegación | `commonMain/.../navigation/` |
| Modificar entry point JS | `jsMain/.../main.kt` — solo si se pide |
| Modificar entry point Wasm | `wasmJsMain/.../main.kt` — solo si se pide |

---

## ERRORES COMUNES — LISTA NEGRA

| Error | Por qué está mal | Solución |
|-------|-----------------|----------|
| `import android.content.Context` en commonMain | API exclusiva de Android | Mover a androidMain/ o usar expect/actual |
| `Color(0xFF6B4EFF)` sin nombre | Ilegible, difícil de mantener | Usar `ColorPrimary` de Color.kt |
| `LazyColumn` con height fijo | Conflicto de constraints | Usar `fillMaxSize()` o `weight(1f)` |
| Crear archivos en jsMain sin necesidad | Rompe la arquitectura compartida | Todo a commonMain primero |
| Modificar build.gradle.kts sin aprobación | Puede romper todos los targets | Pedir aprobación, listar el cambio exacto |
| `remember { mutableStateOf() }` en el body de un Screen sin ViewModel | Estado no sobrevive recomposición | Usar ViewModel o hoisting |

---

## REPORTE FINAL OBLIGATORIO

Al terminar cada tarea, responder exactamente así:

```
✅ COMPLETADO:
  - composeApp/src/commonMain/.../[archivo.kt] — qué hace

⏭️ PENDIENTE:
  - [lo que quedó fuera del scope de esta tarea]

⚠️ DECISIONES TOMADAS:
  - [decisiones de implementación no especificadas en el skill]

❓ PREGUNTAS:
  - [ambigüedades que necesitan respuesta antes de continuar]
```