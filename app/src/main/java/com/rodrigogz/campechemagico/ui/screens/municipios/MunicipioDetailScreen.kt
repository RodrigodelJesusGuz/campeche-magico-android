package com.rodrigogz.campechemagico.ui.screens.municipios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.data.model.Restaurante
import com.rodrigogz.campechemagico.data.model.Sitio
import com.rodrigogz.campechemagico.data.repository.RestauranteRepository
import com.rodrigogz.campechemagico.data.repository.SitioRepository
import com.rodrigogz.campechemagico.ui.components.ZoomButtons
import com.rodrigogz.campechemagico.ui.theme.rememberTextSize
import com.rodrigogz.campechemagico.ui.viewmodel.MunicipiosViewModel
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MunicipioDetailScreen(
    municipioId: Int,
    viewModel: MunicipiosViewModel = viewModel(),
    onBack: () -> Unit = {},
    onSitioClick: (Int) -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val municipio = viewModel.getMunicipioById(municipioId)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    // Repositorios para obtener sitios y restaurantes del municipio
    val sitioRepository = remember { SitioRepository() }
    val restauranteRepository = remember { RestauranteRepository() }

    val sitios = remember(municipioId) {
        sitioRepository.getSitiosByMunicipio(municipioId)
    }

    val restaurantes = remember(municipioId) {
        restauranteRepository.getRestaurantesByMunicipio(municipioId)
    }

    LaunchedEffect(Unit) {
        ttsManager.initialize()
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }

    if (municipio == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.municipio_not_found))
        }
        return
    }

    val nombre = if (currentLanguage == "es") municipio.nombre else municipio.nombreEn
    val descripcion = if (currentLanguage == "es") municipio.descripcion else municipio.descripcionEn

    // Tamaño de texto dinámico
    val textSize = rememberTextSize()

    // Pre-cargar strings fuera del onClick
    val backText = stringResource(R.string.back)
    val shareText = stringResource(R.string.share)
    val visitMunicipalityText = stringResource(R.string.visit_municipality, nombre, descripcion)
    val appTitle = stringResource(R.string.home_title)
    val stopText = stringResource(R.string.stop)
    val narrateText = stringResource(R.string.narrate)
    val viewOnMapText = stringResource(R.string.view_on_map)
    val campecheMexicoText = stringResource(R.string.campeche_mexico)
    val aboutMunicipalityText = stringResource(R.string.about_municipality, nombre)
    val sitiosCountText = stringResource(R.string.sites_of_interest_count, sitios.size)
    val restaurantesCountText = stringResource(R.string.restaurants_count, restaurantes.size)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = nombre,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = backText
                        )
                    }
                },
                actions = {
                    // Botones de Zoom
                    ZoomButtons()

                    // Botón de Compartir
                    IconButton(onClick = {
                        IntentHelper.shareText(
                            context,
                            visitMunicipalityText,
                            appTitle
                        )
                    }) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = shareText
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón TTS
                FloatingActionButton(
                    onClick = {
                        if (isSpeaking) {
                            ttsManager.stop()
                            isSpeaking = false
                        } else {
                            ttsManager.speak(descripcion, currentLanguage)
                            isSpeaking = true
                        }
                    },
                    containerColor = MaterialTheme.colorScheme.secondary
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                        contentDescription = if (isSpeaking) stopText else narrateText
                    )
                }

                // Botón Google Maps
                FloatingActionButton(
                    onClick = {
                        IntentHelper.openGoogleMaps(
                            context,
                            municipio.latitud,
                            municipio.longitud,
                            nombre,
                            municipio.googleMapsUrl
                        )
                    },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = Icons.Default.Map,
                        contentDescription = viewOnMapText
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Header con imagen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                Image(
                    painter = painterResource(municipio.imagenRes),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.7f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = nombre,
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = campecheMexicoText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }

            // Contenido
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = aboutMunicipalityText,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = textSize,
                    lineHeight = textSize * 1.5
                )

                // Sitios de Interés
                if (sitios.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = sitiosCountText,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(sitios) { sitio ->
                            SitioMiniCard(
                                sitio = sitio,
                                onClick = { onSitioClick(sitio.id) }
                            )
                        }
                    }
                }

                // Restaurantes
                if (restaurantes.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = restaurantesCountText,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(restaurantes) { restaurante ->
                            RestauranteMiniCard(restaurante = restaurante)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(80.dp)) // Espacio para los FABs
            }
        }
    }
}

@Composable
fun SitioMiniCard(
    sitio: Sitio,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .height(150.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = sitio.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                contentDescription = sitio.nombre,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                if (sitio.patrimonio) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "UNESCO",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
                Text(
                    text = sitio.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun RestauranteMiniCard(restaurante: Restaurante) {
    Card(
        modifier = Modifier
            .width(180.dp)
            .height(140.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = restaurante.imagenRes),
                contentDescription = restaurante.nombre,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = restaurante.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = restaurante.tipo,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFB300),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = restaurante.calificacion.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
