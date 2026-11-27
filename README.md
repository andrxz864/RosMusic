# RosMusic Android

Aplicación Android nativa en Kotlin + Jetpack Compose.

## Estado actual

Esta es la estructura inicial del proyecto. Incluye una primera pantalla oscura, navegación básica y una base de reproductor con Media3/ExoPlayer.

Todavía NO incluye:
- Catálogo o proveedor de música conectado.
- Inicio de sesión.
- Búsqueda real de canciones.
- AutoMix o Crossfade funcionales.
- APK compilada y probada.

## Abrir y compilar

Abre este repositorio como proyecto en Android Studio. Cuando Gradle termine de sincronizar, usa **Build > Build APK(s)**.

## Arquitectura prevista

El motor de reproducción debe comunicarse con proveedores mediante adaptadores para poder cambiar el catálogo sin rehacer la interfaz. Las transiciones AutoMix y Crossfade se implementarán después de confirmar las capacidades y condiciones del proveedor de audio.
