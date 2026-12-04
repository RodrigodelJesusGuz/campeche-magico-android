package com.rodrigogz.campechemagico.ui.screens.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.utils.LocaleHelper
import com.rodrigogz.campechemagico.data.model.Alerta
import com.rodrigogz.campechemagico.data.model.DatoInteresante
import com.rodrigogz.campechemagico.data.model.Evento
import com.rodrigogz.campechemagico.data.model.Restaurante
import com.rodrigogz.campechemagico.data.model.TipoAlerta
import com.rodrigogz.campechemagico.data.repository.CuponRepository
import com.rodrigogz.campechemagico.ui.components.CuponBottomSheet
import com.rodrigogz.campechemagico.ui.components.CuponModal
import com.rodrigogz.campechemagico.ui.viewmodel.HomeViewModel
import com.rodrigogz.campechemagico.utils.CuponPreferences
import com.rodrigogz.campechemagico.utils.OnboardingPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val context = LocalContext.current
    val cuponRepository = remember { CuponRepository() }

    // Estados para cupones
    var showCuponBottomSheet by remember { mutableStateOf(false) }
    var showAutoCupon by remember { mutableStateOf(false) }
    var autoCupon by remember { mutableStateOf(cuponRepository.getRandomCupon()) }

    // Verificar si debe mostrar cupón automático al cargar la pantalla
    // Solo mostrar si el onboarding ya está completado
    LaunchedEffect(Unit) {
        val onboardingCompleted = OnboardingPreferences.isOnboardingCompleted(context)
        if (onboardingCompleted && CuponPreferences.shouldShowCupon(context)) {
            autoCupon = cuponRepository.getRandomCupon()
            showAutoCupon = true
            CuponPreferences.updateLastShownTimestamp(context)
        }
    }

    // Modal automático de cupón
    if (showAutoCupon) {
        CuponModal(
            cupon = autoCupon,
            isVisible = true,
            onDismiss = { showAutoCupon = false }
        )
    }

    // Bottom Sheet de lista de cupones
    if (showCuponBottomSheet) {
        CuponBottomSheet(
            cupones = cuponRepository.getAllCupones(),
            onDismiss = { showCuponBottomSheet = false }
        )
    }

    // Contenido principal con FAB
    Box(modifier = Modifier.fillMaxSize()) {
        HomeScreenContent(viewModel = viewModel)

        // FAB de cupones - centro derecha, pequeño y verde
        SmallFloatingActionButton(
            onClick = { showCuponBottomSheet = true },
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 16.dp),
            containerColor = Color(0xFF4CAF50), // Verde
            contentColor = Color.White
        ) {
            Icon(
                imageVector = Icons.Default.LocalOffer,
                contentDescription = stringResource(R.string.promotions),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenContent(
    viewModel: HomeViewModel = viewModel()
) {
    val eventos by viewModel.eventos.collectAsState()
    val restaurantes by viewModel.restaurantes.collectAsState()
    val datoInteresante by viewModel.datoInteresante.collectAsState()
    val alertasUrgentes by viewModel.alertasUrgentes.collectAsState()
    val avisos by viewModel.avisos.collectAsState()
    val eventosInformativos by viewModel.eventosInformativos.collectAsState()
    val isNetworkAvailable by viewModel.isNetworkAvailable.collectAsState()

    var selectedEvento by remember { mutableStateOf<Evento?>(null) }
    var selectedRestaurante by remember { mutableStateOf<Restaurante?>(null) }
    val sheetState = rememberModalBottomSheetState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // Header Hero
        item {
            HeroHeader()
        }

        // Eventos Próximos - Carrusel Auto-deslizante
        item {
            SectionTitle(stringResource(R.string.section_upcoming_events))
            if (eventos.isNotEmpty()) {
                EventosCarousel(
                    eventos = eventos,
                    onEventoClick = { selectedEvento = it }
                )
            }
        }

        // Restaurantes Recomendados
        item {
            Spacer(modifier = Modifier.height(8.dp))
            SectionTitle(stringResource(R.string.section_recommended_restaurants))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(restaurantes) { restaurante ->
                    RestauranteCard(
                        restaurante = restaurante,
                        onClick = { selectedRestaurante = restaurante }
                    )
                }
            }
        }

        // Aviso de Conexión (si no hay internet)
        if (!isNetworkAvailable) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    OfflineWarningCard()
                }
            }
        }

        // Espectáculos y Eventos Especiales
        if (eventosInformativos.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle(stringResource(R.string.section_special_events))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    eventosInformativos.forEach { evento ->
                        AlertaCard(evento)
                    }
                }
            }
        }

        // Datos Interesantes de Campeche (solo 1 aleatorio)
        item {
            Spacer(modifier = Modifier.height(24.dp))
            SectionTitle(stringResource(R.string.section_interesting_fact))
            datoInteresante?.let { dato ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    DatoInteresanteCard(dato)
                }
            }
        }

        // Alertas Urgentes
        if (alertasUrgentes.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle(stringResource(R.string.section_urgent_alerts))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    alertasUrgentes.forEach { alerta ->
                        AlertaCard(alerta)
                    }
                }
            }
        }

        // Avisos Informativos
        if (avisos.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                SectionTitle(stringResource(R.string.section_notices))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    avisos.forEach { aviso ->
                        AlertaCard(aviso)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    // Modal para Evento
    selectedEvento?.let { evento ->
        ModalBottomSheet(
            onDismissRequest = { selectedEvento = null },
            sheetState = sheetState
        ) {
            EventoDetailBottomSheet(evento = evento)
        }
    }

    // Modal para Restaurante
    selectedRestaurante?.let { restaurante ->
        ModalBottomSheet(
            onDismissRequest = { selectedRestaurante = null },
            sheetState = sheetState
        ) {
            RestauranteDetailBottomSheet(restaurante = restaurante)
        }
    }
}

@Composable
fun HeroHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.banner_home_campeche),
            contentDescription = "Campeche",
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
                text = stringResource(R.string.home_title),
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(R.string.home_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EventosCarousel(
    eventos: List<Evento>,
    onEventoClick: (Evento) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { eventos.size })
    var userInteracting by remember { mutableStateOf(false) }

    // Auto-scroll mejorado - más fluido
    LaunchedEffect(Unit) {
        while (true) {
            delay(4500) // 4.5 segundos entre cambios
            if (!userInteracting && eventos.size > 1) {
                val nextPage = (pagerState.currentPage + 1) % eventos.size
                pagerState.animateScrollToPage(
                    page = nextPage,
                    animationSpec = tween(
                        durationMillis = 600,
                        easing = EaseInOut
                    )
                )
            }
        }
    }

    // Detectar cuando el usuario está interactuando
    LaunchedEffect(pagerState.isScrollInProgress) {
        if (pagerState.isScrollInProgress) {
            userInteracting = true
        }
    }

    // Reactivar auto-scroll después de que el usuario deja de interactuar
    LaunchedEffect(pagerState.currentPage) {
        if (userInteracting) {
            delay(10000) // 10 segundos de espera
            userInteracting = false
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Pager
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 16.dp,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            EventoCard(
                evento = eventos[page],
                onClick = { onEventoClick(eventos[page]) }
            )
        }

        // Indicadores (dots)
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(eventos.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (isSelected) 8.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (isSelected)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                        )
                )
            }
        }
    }
}

@Composable
fun EventoCard(
    evento: Evento,
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") evento.nombre else evento.nombreEn
    val featuredText = stringResource(R.string.featured_event)

    // Animación de pulso para eventos destacados
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale = infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val pulseBorderAlpha = infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseBorderAlpha"
    )

    Card(
        modifier = Modifier
            .width(320.dp)
            .height(200.dp)
            .then(
                if (evento.isDestacado) {
                    Modifier.scale(pulseScale.value)
                } else Modifier
            )
            .then(
                if (evento.isDestacado) {
                    Modifier.border(
                        width = 3.dp,
                        color = Color(0xFF9C27B0).copy(alpha = pulseBorderAlpha.value),
                        shape = RoundedCornerShape(12.dp)
                    )
                } else Modifier
            )
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (evento.isDestacado) 8.dp else 4.dp
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(evento.imagenRes),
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
                                Color.Black.copy(alpha = 0.8f)
                            )
                        )
                    )
            )

            // Badge EN VIVO / HOY (superior izquierda)
            if (evento.enVivo) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .scale(pulseScale.value), // Animación pulsante
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFE53935), // Rojo vibrante
                    shadowElevation = 6.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        // Punto pulsante
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(Color.White, shape = CircleShape)
                        )
                        Text(
                            text = "ACTIVO AHORA",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Badge DESTACADO (superior derecha)
            if (evento.isDestacado) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFF9C27B0),
                    shadowElevation = 4.dp
                ) {
                    Text(
                        text = featuredText,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Event,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = evento.fecha,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}

@Composable
fun RestauranteCard(
    restaurante: Restaurante,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .height(220.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                Image(
                    painter = painterResource(id = restaurante.imagenRes),
                    contentDescription = restaurante.nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = restaurante.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = restaurante.tipo,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFB300),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = restaurante.calificacion.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// Modal Bottom Sheets

@Composable
fun EventoDetailBottomSheet(evento: Evento) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") evento.nombre else evento.nombreEn
    val descripcion = if (currentLanguage == "es") evento.descripcion else evento.descripcionEn
    val lugar = if (currentLanguage == "es") evento.lugar else evento.lugarEn

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(bottom = 32.dp)
    ) {
        // Imagen del evento
        Image(
            painter = painterResource(evento.imagenRes),
            contentDescription = nombre,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = nombre,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Fecha
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Event,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = evento.fecha,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Ubicación
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = lugar,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Descripción
        Text(
            text = descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun RestauranteDetailBottomSheet(restaurante: Restaurante) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(bottom = 32.dp)
    ) {
        // Imagen del restaurante
        Image(
            painter = painterResource(id = restaurante.imagenRes),
            contentDescription = restaurante.nombre,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = restaurante.nombre,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Tipo de cocina
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Text(
                text = restaurante.tipo,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Calificación
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = Color(0xFFFFB300),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "${restaurante.calificacion}/5.0",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Descripción
        Text(
            text = restaurante.descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun DatoInteresanteCard(dato: DatoInteresante) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val titulo = if (currentLanguage == "es") dato.titulo else dato.tituloEn
    val descripcion = if (currentLanguage == "es") dato.dato else dato.datoEn

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = getIconForDato(dato.icono),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun AlertaCard(alerta: Alerta) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val titulo = if (currentLanguage == "es") alerta.titulo else alerta.tituloEn
    val mensaje = if (currentLanguage == "es") alerta.mensaje else alerta.mensajeEn

    val (backgroundColor, iconColor, icon) = when (alerta.tipo) {
        TipoAlerta.CLIMA -> Triple(
            MaterialTheme.colorScheme.tertiaryContainer,
            MaterialTheme.colorScheme.onTertiaryContainer,
            Icons.Default.WbCloudy
        )
        TipoAlerta.MAREA -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            Icons.Default.Waves
        )
        TipoAlerta.SEGURIDAD -> Triple(
            Color(0xFFFFEBEE),
            Color(0xFFD32F2F),
            Icons.Default.Warning
        )
        TipoAlerta.EVENTO -> Triple(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
            Icons.Default.Event
        )
        TipoAlerta.TRANSPORTE -> Triple(
            Color(0xFFFFF3E0),
            Color(0xFFE65100),
            Icons.Default.DirectionsCar
        )
        TipoAlerta.SALUD -> Triple(
            Color(0xFFE8F5E9),
            Color(0xFF2E7D32),
            Icons.Default.LocalHospital
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = titulo,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = iconColor
                    )
                    Text(
                        text = alerta.fecha,
                        style = MaterialTheme.typography.labelSmall,
                        color = iconColor.copy(alpha = 0.7f)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = mensaje,
                    style = MaterialTheme.typography.bodySmall,
                    color = iconColor.copy(alpha = 0.9f)
                )
            }
        }
    }
}

fun getIconForDato(iconName: String): ImageVector {
    return when (iconName) {
        "public" -> Icons.Default.Public
        "castle" -> Icons.Default.Castle
        "waves" -> Icons.Default.Waves
        "temple" -> Icons.Default.AccountBalance
        "palette" -> Icons.Default.Palette
        "oil_barrel" -> Icons.Default.LocalGasStation
        else -> Icons.Default.Info
    }
}

@Composable
fun OfflineWarningCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF3E0) // Naranja claro
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.CloudOff,
                contentDescription = null,
                tint = Color(0xFFE65100), // Naranja oscuro
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.no_internet_connection),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.alerts_not_updated),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFE65100).copy(alpha = 0.9f)
                )
            }
        }
    }
}
