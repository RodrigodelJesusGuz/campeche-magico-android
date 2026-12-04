package com.rodrigogz.campechemagico.ui.screens.sitios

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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.rodrigogz.campechemagico.data.model.DatoHistoricoDetallado
import com.rodrigogz.campechemagico.data.model.EpocaHistorica
import com.rodrigogz.campechemagico.data.repository.DatoHistoricoDetalladoRepository
import com.rodrigogz.campechemagico.ui.components.ZoomButtons
import com.rodrigogz.campechemagico.ui.theme.rememberTextSize
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoriaScreen(
    viewModel: SitiosViewModel = viewModel(),
    onEpocaClick: (Int) -> Unit = {}
) {
    val epocas by viewModel.epocasHistoricas.collectAsState()
    val datosHistoricosRepo = remember { DatoHistoricoDetalladoRepository() }
    val datosHistoricos = datosHistoricosRepo.getAllDatosHistoricos()

    var selectedDato by remember { mutableStateOf<DatoHistoricoDetallado?>(null) }
    val sheetState = rememberModalBottomSheetState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.banner_historia_timeline),
                    contentDescription = null,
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
                        text = stringResource(R.string.journey_through_time),
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.from_maya_to_present),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Timeline Horizontal
            Text(
                text = stringResource(R.string.historical_timeline),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(epocas) { epoca ->
                    EpocaTimelineCard(
                        epoca = epoca,
                        onClick = { onEpocaClick(epoca.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Título de la sección de datos históricos
            Text(
                text = stringResource(R.string.historical_highlights),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.historical_highlights_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjetas de datos históricos
            datosHistoricos.forEach { dato ->
                DatoHistoricoCard(
                    dato = dato,
                    onClick = { selectedDato = dato }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
    }

    // Bottom Sheet para mostrar el dato completo
    if (selectedDato != null) {
        ModalBottomSheet(
            onDismissRequest = { selectedDato = null },
            sheetState = sheetState
        ) {
            DatoHistoricoDetailContent(dato = selectedDato!!)
        }
    }
}

@Composable
fun EpocaTimelineCard(
    epoca: EpocaHistorica,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)

    val titulo = if (currentLanguage == "es") epoca.titulo else epoca.tituloEn
    val periodo = if (currentLanguage == "es") epoca.periodo else epoca.periodoEn
    val descripcionBreve = if (currentLanguage == "es") epoca.descripcionBreve else epoca.descripcionBreveEn

    Card(
        modifier = Modifier
            .width(280.dp)
            .height(320.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Imagen de fondo
            Image(
                painter = painterResource(id = epoca.imagenRes),
                contentDescription = titulo,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Gradiente y contenido
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(epoca.color).copy(alpha = 0.9f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                // Badge con periodo
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White.copy(alpha = 0.9f)
                ) {
                    Text(
                        text = periodo,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(epoca.color),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Título
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Descripción breve
                Text(
                    text = descripcionBreve,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.95f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Indicador de ver más
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = stringResource(R.string.audio_available),
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.tap_to_listen),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpocaDetailScreen(
    epocaId: Int,
    viewModel: SitiosViewModel = viewModel(),
    onBack: () -> Unit = {}
) {
    val epoca = viewModel.getEpocaById(epocaId) ?: return

    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    val titulo = if (currentLanguage == "es") epoca.titulo else epoca.tituloEn
    val periodo = if (currentLanguage == "es") epoca.periodo else epoca.periodoEn
    val descripcionCompleta = if (currentLanguage == "es") epoca.descripcionCompleta else epoca.descripcionCompletaEn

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
                        text = titulo,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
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
                    containerColor = Color(epoca.color),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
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
                        ttsManager.speak(descripcionCompleta, currentLanguage)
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                Image(
                    painter = painterResource(id = epoca.imagenRes),
                    contentDescription = titulo,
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
                                    Color(epoca.color).copy(alpha = 0.6f)
                                )
                            )
                        )
                )
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = periodo,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(epoca.color),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            // Contenido
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = descripcionCompleta,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = textSize,
                    lineHeight = textSize * 1.5
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Tip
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
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = stringResource(R.string.tap_fab_to_listen),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DatoHistoricoCard(
    dato: DatoHistoricoDetallado,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val titulo = if (currentLanguage == "es") dato.titulo else dato.tituloEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Número de orden
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "${dato.id}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Título
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Icono de expandir
            Icon(
                imageVector = Icons.Default.VolumeUp,
                contentDescription = stringResource(R.string.tap_to_read),
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun DatoHistoricoDetailContent(dato: DatoHistoricoDetallado) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }

    val titulo = if (currentLanguage == "es") dato.titulo else dato.tituloEn
    val descripcion = if (currentLanguage == "es") dato.descripcion else dato.descripcionEn
    val datoDestacable = if (currentLanguage == "es") dato.datoDestacable else dato.datoDestacableEn

    val contenidoCompleto = "$titulo.\n\n$descripcion\n\n$datoDestacable"

    LaunchedEffect(Unit) {
        ttsManager.initialize()
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            ttsManager.shutdown()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Número y título
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = "${dato.id}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = titulo,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Descripción
        Text(
            text = descripcion,
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = MaterialTheme.typography.bodyLarge.fontSize * 1.5
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Dato destacable
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = stringResource(R.string.notable_fact),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = datoDestacable,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    lineHeight = MaterialTheme.typography.bodyMedium.fontSize * 1.5
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Botón TTS
        Button(
            onClick = {
                if (isSpeaking) {
                    ttsManager.stop()
                    isSpeaking = false
                } else {
                    ttsManager.speak(contenidoCompleto, currentLanguage)
                    isSpeaking = true
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (isSpeaking)
                    stringResource(R.string.stop)
                else
                    stringResource(R.string.narrate),
                style = MaterialTheme.typography.titleSmall
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}
