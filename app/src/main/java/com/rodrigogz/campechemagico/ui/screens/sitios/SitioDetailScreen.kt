package com.rodrigogz.campechemagico.ui.screens.sitios

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Sitio
import com.rodrigogz.campechemagico.ui.components.ZoomButtons
import com.rodrigogz.campechemagico.ui.theme.rememberTextSize
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SitioDetailScreen(
    sitioId: Int,
    viewModel: SitiosViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val sitio = viewModel.getSitioById(sitioId)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    // Pre-cargar strings
    val backText = stringResource(R.string.back)
    val shareText = stringResource(R.string.share)
    val stopText = stringResource(R.string.stop)
    val narrateText = stringResource(R.string.narrate)
    val viewOnMapText = stringResource(R.string.view_on_map)
    val siteNotFoundText = stringResource(R.string.site_not_found)

    LaunchedEffect(Unit) {
        ttsManager.initialize()
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }

    if (sitio == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(siteNotFoundText)
        }
        return
    }

    // Campos bilingües del modelo
    val nombre = if (currentLanguage == "es") sitio.nombre else sitio.nombreEn
    val descripcionBreve = if (currentLanguage == "es") sitio.descripcionBreve else sitio.descripcionBreveEn
    val descripcionCompleta = if (currentLanguage == "es") sitio.descripcionCompleta else sitio.descripcionCompletaEn
    val horario = if (currentLanguage == "es") sitio.horario else sitio.horarioEn
    val costoEntrada = if (currentLanguage == "es") sitio.costoEntrada else sitio.costoEntradaEn

    // Tamaño de texto dinámico
    val textSize = rememberTextSize()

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
                            "Visita $nombre en Campeche\n\n$descripcionBreve",
                            "Campeche Mágico"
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
                            ttsManager.speak(descripcionCompleta, currentLanguage)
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
                            sitio.latitud,
                            sitio.longitud,
                            nombre,
                            sitio.googleMapsUrl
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
            // Galería de imágenes
            ImageGallery(images = sitio.imagenes)

            // Badge UNESCO si aplica
            if (sitio.patrimonio) {
                Surface(
                    modifier = Modifier.padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.unesco_world_heritage),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Contenido
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = descripcionBreve,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Información práctica
                if (horario != null || costoEntrada != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.practical_info),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            if (horario != null) {
                                InfoRow(
                                    icon = Icons.Default.Schedule,
                                    label = stringResource(R.string.schedule),
                                    value = horario
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                            }

                            if (costoEntrada != null) {
                                InfoRow(
                                    icon = Icons.Default.Money,
                                    label = stringResource(R.string.cost),
                                    value = costoEntrada
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Descripción completa
                Text(
                    text = stringResource(R.string.about_this_place),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = descripcionCompleta,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = textSize,
                    lineHeight = textSize * 1.5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Tip de ubicación
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Map,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.how_to_get_there),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = stringResource(R.string.tap_map_button),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(80.dp)) // Espacio para los FABs
            }
        }
    }
}

@Composable
fun ImageGallery(images: List<Int>) {
    var currentPage by remember { mutableIntStateOf(0) }

    // Pre-cargar strings
    val previousText = stringResource(R.string.previous)
    val nextText = stringResource(R.string.next)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        Image(
            painter = painterResource(images[currentPage]),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Indicadores
        if (images.size > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                images.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                color = if (index == currentPage)
                                    MaterialTheme.colorScheme.primary
                                else
                                    Color.White.copy(alpha = 0.5f),
                                shape = CircleShape
                            )
                    )
                }
            }

            // Botones de navegación
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (currentPage > 0) {
                    IconButton(
                        onClick = { currentPage-- },
                        modifier = Modifier.background(
                            color = Color.Black.copy(alpha = 0.5f),
                            shape = CircleShape
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = previousText,
                            tint = Color.White
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(48.dp))
                }

                if (currentPage < images.size - 1) {
                    IconButton(
                        onClick = { currentPage++ },
                        modifier = Modifier.background(
                            color = Color.Black.copy(alpha = 0.5f),
                            shape = CircleShape
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = nextText,
                            tint = Color.White
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(48.dp))
                }
            }
        }
    }
}

@Composable
fun InfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}
