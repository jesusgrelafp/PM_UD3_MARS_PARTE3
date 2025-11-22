# Fotos de Marte
==================================

**Fotos de Marte** es una app de demostración que muestra imágenes reales de la superficie de Marte. Estas fotos fueron capturadas por los rovers de la NASA y los datos se almacenan en un servidor web como un servicio REST.

Esta app sirve para aprender cómo usar [Retrofit](https://square.github.io/retrofit/) para hacer solicitudes REST, [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization) para deserializar JSON en objetos de datos de Kotlin, y [Coil](https://coil-kt.github.io/coil/) para cargar imágenes desde URLs.

## Requisitos previos
--------------

Antes de empezar, deberías conocer:
- Cómo crear funciones Composable.
- Cómo usar componentes de arquitectura, incluyendo ViewModel.
- Cómo trabajar con coroutines para tareas de larga duración.
- Cómo usar *lazy grid*.

## Comenzando
---------------

1. [Instala Android Studio](https://developer.android.com/studio/install.html), si aún no lo tienes.
2. Descarga el ejemplo.
3. Importa el ejemplo en Android Studio.
4. Compila y ejecuta la app.

## [Aprende construyendo esta app con los codelabs del curso Android Basics con Compose](https://developer.android.com/courses/android-basics-compose/course)

### [Obtener datos de internet](https://developer.android.com/codelabs/basic-android-kotlin-compose-getting-data-internet)
Aprende a usar bibliotecas de la comunidad para conectarte a un servicio web y recuperar datos que se mostrarán en tu app Android con Kotlin Compose.

### [Agregar repositorio y DI manual](https://developer.android.com/codelabs/basic-android-kotlin-compose-add-repository)
Mejora la arquitectura de la app separando las llamadas de red en un repositorio dedicado.

### [Cargar y mostrar imágenes desde internet](https://developer.android.com/codelabs/basic-android-kotlin-compose-load-images)
Usa la biblioteca Coil para cargar y mostrar fotos desde internet en tu app Android Compose.  
