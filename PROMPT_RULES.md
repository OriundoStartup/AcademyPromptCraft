# PROMPT_RULES.md — Control del Agente · AcademyPromptCraft
> Cómo escribir prompts efectivos para Compose Multiplatform.
> Leer antes de dar cualquier instrucción al agente.

---

## 1. FRASE DE ARRANQUE — USAR AL INICIO DE CADA SESIÓN

Copiar y pegar esto exacto al empezar:

```
Lee los archivos CLAUDE.md, WEB_SKILL.md y DESIGN_SYSTEM.md en ese orden.
Por cada archivo, confirma que lo leíste citando UNA regla importante de cada uno.
Solo cuando hayas confirmado los tres estarás listo para recibir tareas.
```

Sin este arranque el agente trabaja sin contexto y toma decisiones propias.

---

## 2. ANATOMÍA DE UN PROMPT EFECTIVO

```
[TAREA]      ← un verbo + un sustantivo. Nada más.
[SCOPE]      ← qué archivos tocar y qué NO tocar
[REFERENCIA] ← qué leer antes de empezar
[OUTPUT]     ← qué reportar al terminar
```

### ❌ Prompt malo (provoca alucinación):
```
"Crea la pantalla de inicio de la academia"
```
El agente asume estructura, inventa componentes, toma decisiones de arquitectura solo.

### ✅ Prompt correcto:
```
[TAREA] Crear HomeScreen.kt en commonMain

[SCOPE]
- Crear SOLO: composeApp/src/commonMain/kotlin/.../ui/screens/HomeScreen.kt
- Puedes usar componentes que ya existan en ui/components/
- NO crear componentes nuevos en esta tarea
- NO modificar build.gradle.kts

[REFERENCIA]
- CLAUDE.md §4 (dónde va cada tipo de código)
- WEB_SKILL.md sección "HomeScreen"
- DESIGN_SYSTEM.md §5 (componentes base)

[OUTPUT] Formato estándar de WEB_SKILL.md
```

---

## 3. PLANTILLAS DE PROMPT

### Plantilla A — Crear Composable nuevo
```
[TAREA] Crear el Composable [NombreComponente] en
composeApp/src/commonMain/kotlin/.../ui/components/[NombreComponente].kt

[PARÁMETROS]
- paramNombre: Tipo  ← descripción de para qué sirve
- onClick: () -> Unit
- modifier: Modifier = Modifier  ← siempre el último

[COMPORTAMIENTO]
- [descripción exacta de qué debe hacer visualmente]
- [si tiene estado propio o es stateless]

[SCOPE]
- Crear SOLO ese archivo
- Usar colores de DESIGN_SYSTEM.md §2 (Color.kt)
- NO modificar otros archivos

[REFERENCIA] DESIGN_SYSTEM.md §5

[OUTPUT] Formato estándar de WEB_SKILL.md
```

---

### Plantilla B — Crear pantalla nueva
```
[TAREA] Crear [NombreScreen].kt en
composeApp/src/commonMain/kotlin/.../ui/screens/

[SECCIONES EN ORDEN]
1. Navbar()
2. [sección 2]
3. [sección 3]

[DATOS]
- Usar mockModules de MockData.kt
- NO hacer llamadas de red

[SCOPE]
- Crear SOLO ese archivo
- NO crear componentes nuevos — usar los existentes en ui/components/

[REFERENCIA]
- WEB_SKILL.md sección "[nombre de pantalla]"
- DESIGN_SYSTEM.md §5, §6

[OUTPUT] Formato estándar de WEB_SKILL.md
```

---

### Plantilla C — Modificar archivo existente
```
[TAREA] Modificar [ruta/archivo.kt] para agregar [FUNCIONALIDAD]

[VERIFICACIÓN PREVIA]
1. Leer el archivo completo
2. Reportar las líneas que vas a cambiar
3. Esperar mi confirmación antes de escribir

[CAMBIOS]
- Agregar: [qué y dónde exactamente]
- NO tocar: [qué no debe cambiar]

[SCOPE]
- Modificar SOLO ese archivo
- NO refactorizar lo que no está relacionado con la tarea

[OUTPUT] Formato estándar de WEB_SKILL.md
```

---

### Plantilla D — Diagnosticar error de compilación
```
[TAREA] Diagnosticar el siguiente error:

[ERROR]
[pegar el mensaje exacto del compilador Kotlin/Gradle]

[CONTEXTO]
- Archivo: [ruta]
- Target que falla: [commonMain / jsMain / wasmJsMain / androidMain]
- Acción que lo produce: [gradle build / run / sync]

[PROCESO]
1. Leer el archivo con el error
2. Identificar causa raíz (no síntoma)
3. Proponer el fix CON explicación
4. Esperar aprobación antes de aplicar

[SCOPE]
- Corregir SOLO lo necesario para resolver el error
- NO refactorizar

[OUTPUT] Formato estándar de WEB_SKILL.md
```

---

## 4. FRASES DE CONTROL

Usar en cualquier momento para redirigir al agente:

| Frase | Efecto |
|-------|--------|
| `"DETENTE. Dime qué ibas a hacer."` | El agente para y declara su plan |
| `"¿Qué archivos vas a tocar?"` | Declara scope antes de actuar |
| `"Solo commonMain, nada más."` | Restricción explícita |
| `"Lee [archivo] y confirma que lo leíste."` | Verifica antes de actuar |
| `"No agregues dependencias."` | Previene cambios en build.gradle.kts |
| `"Muéstrame el código antes de guardarlo."` | Propone sin ejecutar |
| `"¿Qué asumiste que no te pedí?"` | Fuerza declaración de suposiciones |

---

## 5. SEÑALES DE ALERTA — El agente está alucinando

Detener si el agente:

- Menciona `import android.*` dentro de un archivo de `commonMain/`
- Crea archivos en `jsMain/` o `wasmJsMain/` sin que se lo pidas
- Modifica `build.gradle.kts` o `settings.gradle.kts` sin aprobación
- Habla de "el componente X que ya creamos" cuando no existe
- Usa un color que no está en `DESIGN_SYSTEM.md §2`
- Propone "refactorizar" algo no relacionado con la tarea
- Dice "asumiré que..." — siempre debe verificar, nunca asumir
- Menciona React, Next.js, TypeScript o npm — stack incorrecto

---

## 6. CHECKLIST DE REVISIÓN DE CÓDIGO

Antes de aceptar código generado:

### Kotlin / Compose
- [ ] No hay `import android.*` en archivos de `commonMain/`
- [ ] `modifier: Modifier = Modifier` es el último parámetro no-lambda
- [ ] Los colores usan nombres (`ColorPrimary`) no hex directos
- [ ] No hay `remember { mutableStateOf() }` sin justificación de estado local

### Arquitectura
- [ ] El archivo está en `commonMain/` (no en un sourceSet específico sin razón)
- [ ] La ruta del paquete coincide con la estructura de carpetas
- [ ] No se modificó `build.gradle.kts` sin aprobación

### Datos
- [ ] No hay `HttpClient`, `fetch()` ni llamadas de red
- [ ] Los datos vienen de `MockData.kt`

### Scope
- [ ] El agente no creó archivos adicionales no pedidos
- [ ] No se agregaron dependencias nuevas