package com.rodrigogz.campechemagico.ui.screens.sitios

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.ui.components.ZoomButtons
import com.rodrigogz.campechemagico.ui.theme.rememberTextSize
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayaDetailScreen(
    playaId: Int,
    viewModel: SitiosViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val playa = viewModel.getPlayaById(playaId)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    // Pre-cargar strings
    val backText = stringResource(R.string.back)
    val shareText = stringResource(R.string.share)
    val stopText = stringResource(R.string.stop)
    val narrateText = stringResource(R.string.narrate)
    val viewOnMapText = stringResource(R.string.view_on_map)
    val beachNotFoundText = stringResource(R.string.beach_not_found)

    LaunchedEffect(Unit) {
        ttsManager.initialize()
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }

    if (playa == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(beachNotFoundText)
        }
        return
    }

    // Campos bilingües del modelo
    val nombre = if (currentLanguage == "es") playa.nombre else playa.nombreEn
    val descripcion = if (currentLanguage == "es") playa.descripcion else playa.descripcionEn
    val actividades = if (currentLanguage == "es") playa.actividades else playa.actividadesEn
    val servicios = if (currentLanguage == "es") playa.servicios else playa.serviciosEn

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
                            "Visita $nombre en Campeche\n\n$descripcion",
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
                            playa.latitud,
                            playa.longitud,
                            nombre,
                            playa.googleMapsUrl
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
            // Imagen principal
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                Image(
                    painter = painterResource(id = playa.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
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

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = textSize,
                    lineHeight = textSize * 1.5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Actividades
                if (actividades.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.activities),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            actividades.forEach { actividad ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = actividad,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Servicios
                if (servicios.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.services),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            servicios.forEach { servicio ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = servicio,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Tip de ubicación
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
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
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.how_to_get_there),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = stringResource(R.string.tap_map_button_exact_location),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(80.dp)) // Espacio para los FABs
            }
        }
    }
}
