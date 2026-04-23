# DESIGN_SYSTEM.md — AcademyPromptCraft · Compose Multiplatform
> Fuente de verdad visual. Leer antes de crear cualquier Composable con UI.

---

## 1. IDENTIDAD VISUAL

**Referencia:** Bendita IA
**Estilo:** Dark · Gradientes azul-violeta · Tipografía grande · Espaciado generoso
**Principio:** Menos elementos, más impacto.

---

## 2. TOKENS DE COLOR

```kotlin
// Color.kt — valores exactos, no inventar variaciones
val ColorBg           = Color(0xFF0D0E14)   // fondo negro-azulado
val ColorSurface      = Color(0xFF13141F)   // cards, navbar
val ColorSurface2     = Color(0xFF1A1D2E)   // hover en surface
val ColorPrimary      = Color(0xFF6B4EFF)   // violeta — botón CTA
val ColorPrimaryHover = Color(0xFF8B6FFF)   // hover del primario
val ColorAccent       = Color(0xFF4D9FFF)   // azul — títulos, highlights
val ColorText         = Color(0xFFEEEAF8)   // blanco cálido — texto principal
val ColorMuted        = Color(0xFF8884A0)   // texto secundario / labels
val ColorBorder       = Color(0x14FFFFFF)   // borde sutil (white 8%)
val ColorBorderHover  = Color(0x33FFFFFF)   // borde hover (white 20%)
val ColorPrimaryBg    = Color(0x1A6B4EFF)   // fondo de badge (primary 10%)
val ColorPrimaryBorder= Color(0x4D6B4EFF)   // borde de badge (primary 30%)
```

---

## 3. TIPOGRAFÍA

```kotlin
// Type.kt
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AcademyTypography = Typography(
    // H1 — títulos de hero
    displayLarge = TextStyle(
        fontSize = 56.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 64.sp,
        letterSpacing = (-1).sp
    ),
    // H2 — títulos de sección
    displayMedium = TextStyle(
        fontSize = 36.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 44.sp
    ),
    // H3 — títulos de card
    titleLarge = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 28.sp
    ),
    // Label / badge (uppercase tracking)
    labelSmall = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 2.sp
    ),
    // Body
    bodyMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Light,
        lineHeight = 26.sp
    ),
    // Mono (números de módulo, terminal)
    bodySmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 1.5.sp
    )
)
```

---

## 4. THEME WRAPPER

```kotlin
// Theme.kt
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val AcademyColorScheme = darkColorScheme(
    background     = ColorBg,
    surface        = ColorSurface,
    primary        = ColorPrimary,
    onPrimary      = ColorText,
    secondary      = ColorAccent,
    onBackground   = ColorText,
    onSurface      = ColorText,
    outline        = ColorBorder
)

@Composable
fun AcademyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AcademyColorScheme,
        typography  = AcademyTypography,
        content     = content
    )
}
```

---

## 5. COMPONENTES BASE

### Navbar
```kotlin
@Composable
fun Navbar(onNavigate: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(ColorBg.copy(alpha = 0.85f))
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Logo
            Text("Academia IA", color = ColorText, fontWeight = FontWeight.SemiBold)

            // Links
            Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
                NavLink("Cursos") { onNavigate("cursos") }
                NavLink("Prompt Studio") { onNavigate("prompt-studio") }
            }

            // CTA
            PrimaryButton("Únete") { onNavigate("registro") }
        }
    }
}
```

### Botón Primario
```kotlin
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = ColorPrimary,
            contentColor   = ColorText
        ),
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(text, fontWeight = FontWeight.Medium)
    }
}
```

### Botón Secundario
```kotlin
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        border = BorderStroke(1.dp, ColorBorder),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = ColorText),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(text)
    }
}
```

### ModuleCard
```kotlin
@Composable
fun ModuleCard(
    number: String,
    title: String,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var hovered by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(ColorSurface)
            .border(
                width = 1.dp,
                color = if (hovered) ColorPrimary.copy(alpha = 0.4f) else ColorBorder,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(24.dp)
            .onPointerEvent(PointerEventType.Enter) { hovered = true }
            .onPointerEvent(PointerEventType.Exit)  { hovered = false }
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "MOD $number",
                style = MaterialTheme.typography.bodySmall,
                color = ColorPrimary
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = ColorText
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = ColorMuted
            )
        }
    }
}
```

### Badge animado (hero)
```kotlin
@Composable
fun AnimatedBadge(text: String) {
    val infiniteTransition = rememberInfiniteTransition()
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue  = 0.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        )
    )

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(ColorPrimaryBg)
            .border(1.dp, ColorPrimaryBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(ColorPrimary.copy(alpha = alpha))
        )
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = ColorPrimaryHover
        )
    }
}
```

### Terminal simulado (Prompt Studio preview)
```kotlin
@Composable
fun PromptTerminal() {
    val lines = listOf(
        Pair("SKILL:", "crear_pantalla_login"),
        Pair("STACK:", "Android · Compose · Firebase Auth"),
        Pair("PATRÓN:", "MVVM · Hilt · Clean Arch"),
        Pair("OUTPUT:", "ViewModel + UI + UseCase + Tests")
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF0A0C0F))
            .border(1.dp, ColorPrimary.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
            .padding(20.dp)
    ) {
        // Dots de la ventana
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            TerminalDot(Color(0xFFFF5F57))
            TerminalDot(Color(0xFFFFBD2E))
            TerminalDot(Color(0xFF28CA41))
        }

        // Líneas de código
        lines.forEach { (key, value) ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(key, color = ColorAccent, fontSize = 12.sp, fontFamily = FontFamily.Monospace)
                Text(value, color = Color(0xFF4AE5A2), fontSize = 12.sp, fontFamily = FontFamily.Monospace)
            }
            Spacer(Modifier.height(4.dp))
        }
    }
}

@Composable
private fun TerminalDot(color: Color) {
    Box(
        modifier = Modifier
            .size(12.dp)
            .clip(CircleShape)
            .background(color.copy(alpha = 0.6f))
    )
}
```

---

## 6. ESPACIADO Y LAYOUT

```kotlin
// Padding estándar de página
val PageHorizontalPadding = 24.dp
val SectionVerticalPadding = 80.dp

// Grid de módulos
LazyVerticalGrid(
    columns = GridCells.Adaptive(minSize = 280.dp),
    horizontalArrangement = Arrangement.spacedBy(16.dp),
    verticalArrangement   = Arrangement.spacedBy(16.dp),
    contentPadding        = PaddingValues(24.dp)
)
```

---

## 7. LO QUE NUNCA DEBE APARECER

```kotlin
❌ color = Color.White          → usar ColorText
❌ color = Color.Gray           → usar ColorMuted
❌ color = Color(0xFF6B4EFF)    → usar ColorPrimary (con nombre)
❌ background = Color.Black     → usar ColorBg
❌ hardcoded fontSize = 16.sp   → usar MaterialTheme.typography.*
❌ import android.*  en commonMain → mover a androidMain/
```