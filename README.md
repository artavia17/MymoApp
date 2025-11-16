# Mymo App - Kotlin Multiplatform

Aplicación multiplataforma desarrollada con Kotlin Multiplatform y Jetpack Compose, siguiendo los principios de Clean Architecture.

## 🏗️ Arquitectura

El proyecto sigue una arquitectura limpia (Clean Architecture) con las siguientes capas:

```
com.app.mymo/
├── core/
│   ├── di/              # Inyección de dependencias (Koin)
│   ├── theme/           # Tema de la aplicación
│   └── utils/           # Utilidades compartidas
├── data/
│   ├── remote/          # Cliente HTTP (Ktor)
│   ├── local/           # Almacenamiento local
│   └── repository/      # Implementación de repositorios
├── domain/
│   ├── model/           # Modelos de dominio
│   ├── usecase/         # Casos de uso
│   └── repository/      # Interfaces de repositorios
└── presentation/
    ├── navigation/      # Navegación de la app
    └── screens/         # Pantallas y ViewModels
```

## 🛠️ Stack Tecnológico

- **Kotlin Multiplatform** - Compartir código entre plataformas
- **Jetpack Compose Multiplatform** - UI declarativa
- **Koin** - Inyección de dependencias
- **Ktor** - Cliente HTTP
- **Kotlinx Serialization** - Serialización JSON
- **Coroutines & Flow** - Programación asíncrona
- **Navigation Compose** - Navegación
- **DataStore** - Persistencia de datos
- **Kotlinx DateTime** - Manejo de fechas

## 📁 Estructura del Proyecto

* [/composeApp](./composeApp/src) - Código compartido entre plataformas
  - [commonMain](./composeApp/src/commonMain/kotlin) - Código común para todas las plataformas
  - [androidMain](./composeApp/src/androidMain/kotlin) - Código específico de Android
  - [iosMain](./composeApp/src/iosMain/kotlin) - Código específico de iOS

* [/iosApp](./iosApp/iosApp) - Aplicación iOS nativa

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…