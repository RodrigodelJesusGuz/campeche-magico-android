# Campeche Mágico — App Turística Nativa (Android)

Aplicación móvil nativa para Android desarrollada en **Kotlin** y **Jetpack Compose** dedicada a promover el turismo, la cultura, la historia y la movilidad en el estado de **Campeche, México**, acompañada de un panel web administrativo para gestión de alertas en tiempo real.

## Características principales

- **Interfaz moderna en Jetpack Compose + Material 3** con soporte para tema **Claro / Oscuro / Sistema**.
- **Soporte bilingüe completo (Español / Inglés)** con cambio de idioma desde el menú lateral.
- **5 secciones principales en navegación inferior:**
  1. **Inicio:** Carrusel de eventos, restaurantes recomendados, datos interesantes y alertas turísticas en tiempo real.
  2. **Explorar:** Catálogo interactivo de los **13 municipios de Campeche**.
  3. **Sitios:** Línea del tiempo histórica, sitios arqueológicos/históricos, playas y rutas temáticas.
  4. **Para Tu Viaje:** Gastronomía tradicional, artesanías y festividades locales.
  5. **Movilidad:** Información de estaciones del Tren Maya, taxis, autobuses y aeropuerto.
- **Acciones rápidas (FABs):** Sistema de cupones promocionales, contactos de emergencia y menú lateral (Navigation Drawer).
- **Panel Web Administrativo (`admin-panel/campeche-admin.html`):** Interfaz en Bootstrap + Firebase Realtime Database para publicar y administrar alertas turísticas.

## Stack tecnológico

- **Lenguaje:** Kotlin (97 archivos fuente)
- **UI:** Jetpack Compose, Material 3, Material Icons Extended, Coil (carga de imágenes)
- **Arquitectura y navegación:** Navigation Compose, ViewModel, StateFlow / Runtime Compose
- **Backend en tiempo real:** Firebase Realtime Database
- **Panel Admin:** HTML5, Bootstrap 5, Firebase JS SDK

## Configuración local

> Por seguridad, las credenciales reales de Firebase fueron excluidas de este repositorio.

1. Clona el repositorio y ábrelo en **Android Studio** (compileSdk 36 / minSdk 30 / JDK 11).
2. Crea un proyecto en [Firebase Console](https://console.firebase.google.com/) con Realtime Database habilitado.
3. Descarga tu archivo `google-services.json` y colócalo en `app/google-services.json` (puedes guiarte con `app/google-services.json.example`).
4. Si deseas usar el panel de administración, reemplaza `databaseURL` en `admin-panel/campeche-admin.html` por la URL de tu proyecto Firebase.
5. Sincroniza Gradle y ejecuta la aplicación en un emulador o dispositivo físico Android.

## Autor

**Rodrigo del Jesus Guzman Reyes**  
Desarrollador de Software | Soporte TI  
[GitHub](https://github.com/RodrigodelJesusGuz)

## Licencia y derechos de uso

Este código se publica únicamente con fines de **portafolio profesional y evaluación técnica**. Consulta el archivo [LICENSE](LICENSE) para más detalles.
