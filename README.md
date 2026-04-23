# AcademyPromptCraft 🚀

[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.0-blue?logo=kotlin)](https://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.7.1-orange)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Wasm](https://img.shields.io/badge/Web-WasmJs-purple)](https://webassembly.org/)

AcademyPromptCraft es la plataforma educativa de próxima generación diseñada para dominar la **Ingeniería de Prompts** y el **Desarrollo Multiplataforma con IA**. 

---

## 📊 1. Informe Ejecutivo (Executive Summary)

### Visión Estratégica
En un mundo donde la IA generativa está redefiniendo el software, **AcademyPromptCraft** no solo enseña teoría; proporciona un entorno interactivo para que los desarrolladores construyan, prueben y desplieguen soluciones reales. Nuestra plataforma utiliza la tecnología **Kotlin Multiplatform (KMP)** para garantizar una experiencia uniforme en Web, Android e iOS con un único código base.

### Propuesta de Valor
*   **Prompt Studio:** Un laboratorio interactivo para prototipar prompts complejos con variables dinámicas.
*   **Simulador SDLC:** Una experiencia gamificada que simula el Ciclo de Vida del Software desde la idea hasta producción.
*   **Curriculum Industrial:** Cursos diseñados bajo estándares reales de la industria (Fundamentos, Desarrollo y Producción).
*   **Eficiencia Técnica:** Reducción del 60% en costos de mantenimiento compartiendo lógica y UI entre plataformas.

---

## 🛠️ 2. Informe Técnico (Technical Report)

### Arquitectura de Software
La aplicación sigue los principios de **Clean Architecture** y **MVVM (Model-View-ViewModel)**, adaptada para un ecosistema Multiplatform:

*   **UI Layer (Compose Multiplatform):** 100% de la interfaz de usuario compartida. Implementa un sistema de diseño propio basado en **Material 3** con temática "Cyber-Dark".
*   **Domain Layer:** Contiene la lógica de negocio pura y las definiciones de modelos (`User`, `Course`, `Lesson`).
*   **Data Layer:** Sistema de persistencia simulado (`FakeDataSource`) diseñado para una fácil migración a Firebase o Ktor Client.
*   **Navigation:** Sistema de navegación customizado que gestiona rutas tipadas y estados de backstack en la web de forma eficiente.

### Stack Tecnológico
*   **Core:** Kotlin Multiplatform (KMP).
*   **Frontend:** Compose Multiplatform (Web/WasmJs, Android, iOS).
*   **Rendering:** Skia Graphics Engine (via Skiko).
*   **Navegación:** Type-safe Navigation Wrapper.
*   **Estado:** StateFlow & Compose State Management.

### Despliegue Web (WasmJs)
La plataforma utiliza el target experimental **wasmJs** para ofrecer un rendimiento cercano al nativo en el navegador, superando las limitaciones tradicionales de JavaScript en renderizado gráfico complejo.

---

## 🚀 Guía de Inicio Rápido

### Requisitos
*   JDK 17 o superior.
*   Android Studio Ladybug o IntelliJ IDEA.

### Ejecución en Web (Entorno de Desarrollo)
```bash
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```
*Accede a: `http://localhost:8080`*

---

## 📁 Estructura del Proyecto
*   `/composeApp`: Código compartido (Lógica y UI).
    *   `commonMain`: El corazón del proyecto.
    *   `wasmJsMain`: Punto de entrada y recursos específicos para Web.
*   `/gradle`: Configuración centralizada de dependencias (Version Catalog).

---

© 2025 **Oriundo Startup** | AcademyPromptCraft es un producto de innovación tecnológica.
