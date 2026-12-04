# 🏛️ Campeche Mágico - Documentación del Proyecto

**App de Turismo para Campeche, México**
Android nativo | Jetpack Compose | Kotlin | Bilingüe (ES/EN)

---

## 📋 RESUMEN EJECUTIVO

Aplicación turística completa para Campeche, México, con información sobre municipios, sitios históricos, playas, gastronomía, artesanías, festividades y movilidad. Sistema bilingüe con 285 strings traducidos. Carrusel auto-deslizante de eventos, sistema de cupones promocionales (cada 8 horas), onboarding completo, Navigation Drawer con temas.

**Estado:** ✅ 100% funcional | ✅ 100% traducido | ✅ Sin errores | ✅ 166 imágenes locales | ✅ Listo para producción

---

## 🎯 ESTRUCTURA DE NAVEGACIÓN

### Bottom Navigation (5 pestañas)
1. **Inicio** - Eventos, restaurantes, datos interesantes, alertas
2. **Explorar** - 13 municipios de Campeche
3. **Sitios** - Historia, sitios históricos, playas, rutas temáticas
4. **Para Tu Viaje** - Artesanías, gastronomía, festividades
5. **Movilidad** - Tren Maya, taxis, autobuses, aeropuerto

### Navigation Drawer
- Header con logo e imagen
- 5 secciones de navegación
- Configuración: Idioma (ES/EN) y Tema (Claro/Oscuro/Sistema)
- Redes sociales, contacto, acerca de
- Footer con versión

### FABs
- **☰ Menú** - Superior derecha (abre drawer)
- **🚨 Emergencias** - Inferior derecha en Home (rojo)
- **🎫 Cupones** - Centro derecha en Home (verde)

---

## 📊 CONTENIDO DE LA APP

| Categoría | Cantidad | Repositorio |
|-----------|----------|-------------|
| Municipios | 13 | MunicipiosRepository |
| Sitios Históricos | 8 | SitiosRepository |
| Playas | 6 | PlayaRepository |
| Rutas Temáticas | 4 | RutaRepository |
| Épocas Históricas | 5 | HistoriaRepository |
| Artesanías | 8 | ArtesaniaRepository |
| Platos Típicos | 8 | GastronomiaRepository |
| Festividades | 8 | FestividadRepository |
| Eventos | 7 | EventoRepository |
| Restaurantes | 10 | RestauranteRepository |
| Hoteles | 10 | HotelRepository |
| Cafeterías | 10 | CafeteriaRepository |
| Datos Interesantes | 12 | DatoInteresanteRepository |
| Alertas/Avisos | 7 | AlertaRepository (Firebase RTDB) |
| Contactos Emergencia | 8 | EmergenciaRepository |
| Estaciones Tren Maya | 7 | TrenMayaRepository |
| Sitios de Taxi | 6 | TaxiRepository |
| Terminales Autobuses | 3 | AutobusRepository |
| Líneas Autobuses | 4 | AutobusRepository |

**Total:** 115+ elementos de contenido en 16+ repositorios

---

## 🌐 SISTEMA BILINGÜE (ES/EN)

### Implementación
- **LocaleHelper.kt** - Gestión de idioma con SharedPreferences
- **LanguageDialog.kt** - Selector obligatorio en primera ejecución
- **MainActivity.kt** - Aplica idioma en `attachBaseContext()`
- **285 strings bilingües** (570 total) en `values/strings.xml` y `values-en/strings.xml`

### Patrón de Traducción
```kotlin
// Obtener idioma actual
val currentLanguage = LocaleHelper.getLanguage(context)

// Campos bilingües del modelo
val nombre = if (currentLanguage == "es") item.nombre else item.nombreEn

// Strings de recursos
Text(text = stringResource(R.string.title))
```

**Todos los modelos principales tienen campos bilingües** (nombre/nombreEn, descripcion/descripcionEn, etc.)

---

## 🗂️ ESTRUCTURA DEL PROYECTO

```
app/src/main/java/com/rodrigogz/campechemagico/
├── data/
│   ├── model/          # 20+ modelos (Municipio, Sitio, Playa, Evento, etc.)
│   └── repository/     # 16+ repositorios (uno por modelo)
├── ui/
│   ├── components/     # ModernHeader, LanguageDialog
│   ├── navigation/     # AppNavigation, Screen, BottomNavItem
│   ├── screens/        # Home, Municipios, Sitios, Info, Movilidad + Detalles
│   ├── theme/          # Color, Type, Theme
│   └── viewmodel/      # 6 ViewModels
├── utils/
│   ├── IntentHelper.kt   # Llamadas, mapas, compartir
│   ├── TTSManager.kt     # Text-to-Speech
│   └── LocaleHelper.kt   # Gestión de idiomas
└── MainActivity.kt       # Entry point con FABs y drawer
```

---

## 🔧 FUNCIONALIDADES PRINCIPALES

- ✅ **Text-to-Speech (TTS)** - Narración en pantallas de detalle
- ✅ **Click-to-Call** - Intents para llamadas
- ✅ **Google Maps** - Integración con coordenadas GPS
- ✅ **Coil Image Loading** - URLs de Unsplash (166 imágenes)
- ✅ **Material Design 3** - Temas claro/oscuro/sistema
- ✅ **Sistema de Idiomas** - ES/EN con persistencia
- ✅ **Onboarding** - Flujo completo en primera ejecución
- ✅ **Carrusel Auto-deslizante** - Eventos con animación
- ✅ **Sistema de Cupones** - Aparecen cada 8 horas
- ✅ **Navigation Drawer** - Menú lateral con configuración
- ✅ **Share Intent** - Compartir contenido
- ✅ **Firebase Realtime Database** - Alertas en tiempo real

---

## 🚀 RESUMEN DE FASES COMPLETADAS

### Fases 1-4
Estructura base, municipios, sitios, playas, artesanías, gastronomía, navegación

### Fase 5
Movilidad (Tren Maya, taxis, autobuses, aeropuerto), sistema de idiomas, FABs

### Fase 6
Internacionalización completa (285 strings ES/EN, todos los modelos bilingües)

### Fase 7A
Inventario de 166 imágenes de Unsplash

### Fase 7B
**Reemplazo de imágenes Unsplash por recursos locales R.drawable**
- ✅ Cat. 1: Municipios (13 imgs) - Modelo + Repository + Screens
- ✅ Cat. 2: Hoteles (13 imgs) - Modelo + Repository + HomeScreen
- ✅ Cat. 3: Sitios (39 imgs) - 3 modelos + Repositories + Screens
- ✅ Cat. 4: Playas (21 imgs) - Modelo + Repository + Screen
- ✅ Cat. 5: Rutas (12 imgs) - Modelo + Repository + Screen
- ✅ Cat. 6: Épocas (6 imgs) - Modelo + Repository + Screen
- ✅ Cat. 7: Artesanías (8 imgs) - Modelo + Repository + Screens
- ✅ Cat. 8: Gastronomía (8 imgs) - Modelo + Repository + Screen
- ✅ Cat. 9-16: Completadas (56 imgs) - Festividades, Eventos, Cafeterías, Restaurantes, Tren Maya, Banners
- **Progreso:** 166/166 imágenes (100% completado)

### Fases 8A/8B
Onboarding completo con asistente de recomendaciones (hoteles, restaurantes, cafés)

### Fase 9
Navigation Drawer con configuración de idioma y tema (claro/oscuro/sistema)

### Fase 10
Carrusel auto-deslizante de eventos con sistema de destacados (animación de pulso)

### Fase 11
Sistema de cupones promocionales (modal automático cada 8 horas, 15 cupones)

### Fase 12
**Actualización de ubicaciones GPS**
- ✅ **Problema resuelto:** Coordenadas GPS corregidas y verificadas
- ✅ Links directos de Google Maps implementados correctamente
- ✅ IntentHelper.kt procesando URLs de Maps correctamente
- ✅ Validación completa de 68 ubicaciones GPS

### Fase 13
**Firebase Realtime Database - Alertas**
- AlertaRepository migrado de datos hardcoded a Firebase RTDB
- Lectura en tiempo real con `callbackFlow` y `ValueEventListener`
- 7 alertas cargadas en Firebase: CLIMA, MAREA, SEGURIDAD, EVENTO, TRANSPORTE, SALUD
- Actualización automática en 1-3 segundos sin refresh manual
- Manejo robusto de errores (no crashea sin internet)
- Interfaz pública preservada (HomeViewModel/HomeScreen sin cambios)
- URL: `https://campeche-magico-1c6af-default-rtdb.firebaseio.com`

---

## 📝 ACTUALIZACIONES RECIENTES (Diciembre 2025)

### ✅ Actualización de Eventos y Festividades
- **EventoRepository:** Fechas actualizadas a 2025/2026, eventos reordenados cronológicamente
- **Nuevo evento:** "Paseo de la Virgen del Carmen" (19 julio 2026) - destacado en carrusel
- **FestividadRepository:** +2 festividades nuevas
  - Paseo de la Virgen del Carmen (19 julio)
  - Encendido de Luces Navideñas (15 diciembre 2025)
- **Inventario actualizado:** 7 eventos, 8 festividades, 166 imágenes totales

### ✅ Eliminación de Precios
- **Artesanías:** Campo `precioReferencia` eliminado del modelo y datos (8 artesanías)
- **Gastronomía:** Campo `precioReferencia` eliminado del modelo y datos (8 platos)
- **UI actualizada:** Pantallas de detalle y cards sin mostrar precios
- **Strings limpiados:** Recursos "precio_referencia" eliminados (ES/EN)
- **Total eliminado:** ~130 líneas de código, 16 valores de precio

### ✅ Fase de Ajustes Finales (Diciembre 2025)

**1. Mejora de Contraste en Playas**
- Gradiente oscuro (80% altura) en tarjetas de PlayaCard
- Texto blanco mejorado sobre imágenes claras

**2. Sistema de Caché y Conexión para Alertas**
- `NetworkHelper.kt` - Detección de conexión en tiempo real
- `AlertaCacheHelper.kt` - Caché local con SharedPreferences + Gson
- AlertaRepository actualizado con sistema de caché automático
- Aviso visual naranja cuando no hay internet
- Alertas disponibles offline

**3. Datos Históricos Detallados**
- `DatoHistoricoDetallado.kt` - Nuevo modelo
- `DatoHistoricoDetalladoRepository.kt` - 8 datos históricos completos (ES/EN)
- HistoriaScreen con tarjetas clickeables y BottomSheet modal
- Sistema TTS integrado para narración completa
- Contenido: Ah-Kim-Pech, Primera Misa, Palo de Tinte, Piratas, Murallas, Separación, Calakmul, Petróleo

**4. Transporte Urbano Municipal**
- `TransporteUrbano.kt` - Modelo con horarios
- `TransporteUrbanoRepository.kt` - 13 municipios con horarios (5 AM - variable)
- MovilidadScreen - Nueva sección expandible
- Iconos camiones 🚌 y combis 🚐 para todos los municipios
- Horarios unificados lunes-domingo
- Nota sobre tarifas locales variables

**5. Ajustes Menores**
- Descripción de San Francisco de Campeche reducida (50%)
- Texto "Nadar" en chips arreglado (no vertical)
- Corrección de strings duplicados

**Strings añadidos:** +18 (ES/EN)
**Archivos nuevos:** 4
**Archivos modificados:** 8

---

## ⚠️ PENDIENTES

### Tema Guinda (Opcional)
- Código implementado pero **desactivado** en UI
- Color base: #9D244D + champagne #D4A574
- Requiere ajuste de paleta de colores
- Archivos listos: `Color.kt`, `Theme.kt`, `ThemePreferences.kt`
- Descomentar en `DrawerContent.kt` líneas 291-314 para activar

---

## 🔮 PRÓXIMAS IMPLEMENTACIONES

### ✅ Alertas - COMPLETADO (Fase 13)
- AlertaRepository migrado a **Firebase Realtime Database**
- 7 alertas con actualización en tiempo real
- Eventos Especiales, Alertas Urgentes y Avisos Informativos funcionando desde Firebase

### ✅ Todas las Fases Completadas
- **Fase 7B** - ✅ 166/166 imágenes migradas a recursos locales (100%)
- **Fase 12** - ✅ Sistema GPS verificado y funcionando correctamente
- **Fase 13** - ✅ Firebase Realtime Database implementado

---

## 🎯 PRÓXIMAS FASES POSIBLES

1. **Testing** - Unit tests, UI tests
2. **Backend API** - Contenido dinámico desde servidor
3. **Favoritos** - Sistema de guardado local
4. **Mapas offline** - Descarga para uso sin conexión
5. **Notificaciones Push** - Alertas mediante Firebase Cloud Messaging

---

## ✅ ESTADO ACTUAL

**Última actualización:** Diciembre 2025 - Proyecto Completado
**Estado:** ✅ 100% Funcional | ✅ Sin errores | ✅ 100% traducido | ✅ Listo para producción
**Compilación:** ✅ Sin errores
**Strings:** 285 bilingües (570 total ES/EN)
**Funcionalidad:** ✅ Carrusel + Cupones + Onboarding + Drawer + Temas + Firebase
**Firebase:** ✅ Alertas en tiempo real desde RTDB
**Imágenes:** ✅ 166/166 locales (100%) - Todas las categorías completadas
**GPS:** ✅ Sistema de ubicaciones verificado y funcionando correctamente

---

## 💡 NOTAS TÉCNICAS CLAVE

### Persistencia (SharedPreferences)
- `language_prefs` - Idioma seleccionado (es/en)
- `theme_prefs` - Tema (LIGHT/DARK/SYSTEM)
- `onboarding_prefs` - Onboarding completado, municipio seleccionado
- `cupon_prefs` - Timestamp de último cupón mostrado

### Pre-carga de Strings
```kotlin
// ✅ CORRECTO - Pre-cargar antes de callbacks
val backText = stringResource(R.string.back)
IconButton(onClick = onBack) {
    Icon(contentDescription = backText)
}
```

### Nombres Propios
NO se traducen en modelos: municipios, sitios, playas, restaurantes, platillos.
Solo se traducen descripciones y textos de UI.

### TTS con Idioma
TTSManager sincroniza con idioma de app: `Locale("es", "MX")` o `Locale.US`

### Firebase Realtime Database
```kotlin
// Patrón implementado en AlertaRepository
private fun getAllAlertasFlow(): Flow<List<Alerta>> = callbackFlow {
    val listener = object : ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) {
            // Convertir DataSnapshot a List<Alerta>
            trySend(alertas)
        }
        override fun onCancelled(error: DatabaseError) {
            trySend(emptyList())
        }
    }
    alertasRef.addValueEventListener(listener)
    awaitClose { alertasRef.removeEventListener(listener) }
}
```
- URL: `https://campeche-magico-1c6af-default-rtdb.firebaseio.com`
- Ruta: `/alertas`
- Actualización automática en tiempo real (1-3 segundos)

---

## 📄 ARCHIVOS DE DOCUMENTACIÓN

- `PROJECT_PROGRESS_V1.md` - Este archivo (compacto y optimizado)
- `INVENTARIO_IMAGENES.txt` - 166 imágenes catalogadas
- `INVENTARIO_UBICACIONES.txt` - 68 ubicaciones GPS
- `alertas.json` - Estructura de datos Firebase (7 alertas)

---

*Desarrollado con Android Studio | Kotlin | Jetpack Compose | Material Design 3*
