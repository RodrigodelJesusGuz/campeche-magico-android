package com.rodrigogz.campechemagico.ui.screens.sitios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.rodrigogz.campechemagico.R
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.utils.LocaleHelper
import coil.compose.rememberAsyncImagePainter
import com.rodrigogz.campechemagico.data.model.Dificultad
import com.rodrigogz.campechemagico.data.model.Playa
import com.rodrigogz.campechemagico.data.model.RutaTematica
import com.rodrigogz.campechemagico.data.model.Sitio
import com.rodrigogz.campechemagico.ui.components.ModernHeader
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SitiosScreen(
    viewModel: SitiosViewModel = viewModel(),
    initialTab: Int = 0,
    onSitioClick: (Int) -> Unit = {},
    onPlayaClick: (Int) -> Unit = {},
    onEpocaClick: (Int) -> Unit = {},
    onRutaClick: (Int) -> Unit = {}
) {
    var selectedTab by remember { mutableIntStateOf(initialTab) }
    val tabs = listOf(
        stringResource(R.string.tab_historia),
        stringResource(R.string.tab_sitios),
        stringResource(R.string.tab_playas),
        stringResource(R.string.tab_rutas)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        ModernHeader(
            title = stringResource(R.string.sitios_title),
            icon = Icons.Default.Place
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTab) {
                0 -> HistoriaScreen(
                    onEpocaClick = onEpocaClick
                )
                1 -> SitiosInteresScreen(
                    viewModel = viewModel,
                    onSitioClick = onSitioClick
                )
                2 -> PlayasScreen(
                    viewModel = viewModel,
                    onPlayaClick = onPlayaClick
                )
                3 -> RutasScreen(
                    viewModel = viewModel,
                    onRutaClick = onRutaClick
                )
            }
        }
    }
}

@Composable
fun SitiosInteresScreen(
    viewModel: SitiosViewModel,
    onSitioClick: (Int) -> Unit = {}
) {
    val sitios by viewModel.sitios.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(sitios) { sitio ->
            SitioCard(
                sitio = sitio,
                onClick = { onSitioClick(sitio.id) }
            )
        }
    }
}

@Composable
fun SitioCard(
    sitio: Sitio,
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") sitio.nombre else sitio.nombreEn
    val descripcion = if (currentLanguage == "es") sitio.descripcionBreve else sitio.descripcionBreveEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Imagen
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .fillMaxHeight()
            ) {
                Image(
                    painter = painterResource(sitio.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                if (sitio.patrimonio) {
                    Surface(
                        modifier = Modifier
                            .padding(8.dp)
                            .align(Alignment.TopEnd),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "UNESCO",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Contenido
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = stringResource(R.string.see_details),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun PlayasScreen(
    viewModel: SitiosViewModel,
    onPlayaClick: (Int) -> Unit = {}
) {
    val playas by viewModel.playas.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(playas) { playa ->
            PlayaCard(
                playa = playa,
                onClick = { onPlayaClick(playa.id) }
            )
        }
    }
}

@Composable
fun PlayaCard(
    playa: Playa,
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") playa.nombre else playa.nombreEn
    val descripcion = if (currentLanguage == "es") playa.descripcion else playa.descripcionEn
    val actividades = if (currentLanguage == "es") playa.actividades else playa.actividadesEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(playa.imagenes.firstOrNull()),
                contentDescription = nombre,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Gradiente oscuro en la parte inferior para mejorar contraste
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.80f)
                    .align(Alignment.BottomStart)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            )
                        )
                    )
            )

            // Contenido de texto
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.95f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    actividades.take(3).forEach { actividad ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
                        ) {
                            Text(
                                text = actividad,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Clip
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RutasScreen(
    viewModel: SitiosViewModel,
    onRutaClick: (Int) -> Unit = {}
) {
    val rutas by viewModel.rutas.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(rutas) { ruta ->
            RutaCard(
                ruta = ruta,
                onClick = { onRutaClick(ruta.id) }
            )
        }
    }
}

@Composable
fun RutaCard(
    ruta: RutaTematica,
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") ruta.nombre else ruta.nombreEn
    val descripcion = if (currentLanguage == "es") ruta.descripcion else ruta.descripcionEn

    val dificultadText = when (ruta.dificultad) {
        Dificultad.FACIL -> stringResource(R.string.difficulty_easy)
        Dificultad.MODERADA -> stringResource(R.string.difficulty_moderate)
        Dificultad.DIFICIL -> stringResource(R.string.difficulty_hard)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Imagen principal
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(ruta.imagenes.firstOrNull()),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Badge de dificultad
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = when (ruta.dificultad) {
                        Dificultad.FACIL -> MaterialTheme.colorScheme.tertiaryContainer
                        Dificultad.MODERADA -> MaterialTheme.colorScheme.secondaryContainer
                        Dificultad.DIFICIL -> MaterialTheme.colorScheme.errorContainer
                    }
                ) {
                    Text(
                        text = dificultadText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = when (ruta.dificultad) {
                            Dificultad.FACIL -> MaterialTheme.colorScheme.onTertiaryContainer
                            Dificultad.MODERADA -> MaterialTheme.colorScheme.onSecondaryContainer
                            Dificultad.DIFICIL -> MaterialTheme.colorScheme.onErrorContainer
                        }
                    )
                }
            }

            // Contenido
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Info chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RutaInfoChip(
                        icon = Icons.Default.Schedule,
                        text = ruta.duracion
                    )
                    RutaInfoChip(
                        icon = Icons.Default.Terrain,
                        text = "${ruta.distanciaKm.toInt()} km"
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = stringResource(R.string.view_full_itinerary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun RutaInfoChip(icon: ImageVector, text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
