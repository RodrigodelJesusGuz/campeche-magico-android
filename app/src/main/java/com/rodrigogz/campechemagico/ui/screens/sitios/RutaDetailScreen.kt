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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Dificultad
import com.rodrigogz.campechemagico.ui.components.ZoomButtons
import com.rodrigogz.campechemagico.ui.theme.rememberTextSize
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutaDetailScreen(
    rutaId: Int,
    viewModel: SitiosViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val ruta = viewModel.getRutaById(rutaId) ?: return

    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    // Campos bilingües del modelo
    val nombre = if (currentLanguage == "es") ruta.nombre else ruta.nombreEn
    val descripcion = if (currentLanguage == "es") ruta.descripcion else ruta.descripcionEn
    val recomendaciones = if (currentLanguage == "es") ruta.recomendaciones else ruta.recomendacionesEn

    // Tamaño de texto dinámico
    val textSize = rememberTextSize()

    // Pre-cargar strings
    val backText = stringResource(R.string.back)
    val stopText = stringResource(R.string.stop)
    val narrateText = stringResource(R.string.narrate)

    LaunchedEffect(Unit) {
        ttsManager.initialize()
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }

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
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (isSpeaking) {
                        ttsManager.stop()
                        isSpeaking = false
                    } else {
                        ttsManager.speak(descripcion + ". " + recomendaciones, currentLanguage)
                        isSpeaking = true
                    }
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                    contentDescription = if (isSpeaking) stopText else narrateText
                )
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
            Image(
                painter = painterResource(id = ruta.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                contentDescription = nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                // Título
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Chips de info
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = when (ruta.dificultad) {
                            Dificultad.FACIL -> MaterialTheme.colorScheme.tertiaryContainer
                            Dificultad.MODERADA -> MaterialTheme.colorScheme.secondaryContainer
                            Dificultad.DIFICIL -> MaterialTheme.colorScheme.errorContainer
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Terrain,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = when (ruta.dificultad) {
                                    Dificultad.FACIL -> MaterialTheme.colorScheme.onTertiaryContainer
                                    Dificultad.MODERADA -> MaterialTheme.colorScheme.onSecondaryContainer
                                    Dificultad.DIFICIL -> MaterialTheme.colorScheme.onErrorContainer
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (ruta.dificultad) {
                                    Dificultad.FACIL -> stringResource(R.string.difficulty_easy)
                                    Dificultad.MODERADA -> stringResource(R.string.difficulty_moderate)
                                    Dificultad.DIFICIL -> stringResource(R.string.difficulty_hard)
                                },
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = when (ruta.dificultad) {
                                    Dificultad.FACIL -> MaterialTheme.colorScheme.onTertiaryContainer
                                    Dificultad.MODERADA -> MaterialTheme.colorScheme.onSecondaryContainer
                                    Dificultad.DIFICIL -> MaterialTheme.colorScheme.onErrorContainer
                                }
                            )
                        }
                    }

                    RutaInfoChip(
                        icon = Icons.Default.Schedule,
                        text = ruta.duracion
                    )

                    RutaInfoChip(
                        icon = Icons.Default.Route,
                        text = "${ruta.distanciaKm.toInt()} km"
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Descripción
                Text(
                    text = stringResource(R.string.description),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = textSize,
                    lineHeight = textSize * 1.5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Mejor época
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.best_time_to_visit),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = ruta.mejorEpoca,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Recomendaciones
                Text(
                    text = stringResource(R.string.recommendations),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = recomendaciones,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón compartir
                OutlinedButton(
                    onClick = {
                        IntentHelper.shareText(
                            context,
                            "Te recomiendo la ruta: $nombre. $descripcion",
                            "Ruta en Campeche"
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(imageVector = Icons.Default.Share, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.share_route))
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
