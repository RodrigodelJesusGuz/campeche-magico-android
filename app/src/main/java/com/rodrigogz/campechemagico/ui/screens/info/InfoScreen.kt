package com.rodrigogz.campechemagico.ui.screens.info

import androidx.compose.foundation.Image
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
import coil.compose.rememberAsyncImagePainter
import com.rodrigogz.campechemagico.data.model.Artesania
import com.rodrigogz.campechemagico.data.model.ContactoEmergencia
import com.rodrigogz.campechemagico.data.model.Festividad
import com.rodrigogz.campechemagico.data.model.ImportanciaFestividad
import com.rodrigogz.campechemagico.data.model.PlatoTipico
import com.rodrigogz.campechemagico.data.model.TipoEmergencia
import com.rodrigogz.campechemagico.data.model.TipoTransporte
import com.rodrigogz.campechemagico.data.model.Transporte
import com.rodrigogz.campechemagico.ui.components.ModernHeader
import com.rodrigogz.campechemagico.ui.viewmodel.InfoViewModel
import com.rodrigogz.campechemagico.ui.viewmodel.SitiosViewModel
import com.rodrigogz.campechemagico.utils.IntentHelper
import com.rodrigogz.campechemagico.utils.LocaleHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(
    infoViewModel: InfoViewModel = viewModel(),
    sitiosViewModel: SitiosViewModel = viewModel(),
    initialTab: Int = 0,
    onArtesaniaClick: (Int) -> Unit = {}
) {
    var selectedTab by remember { mutableIntStateOf(initialTab) }
    val tabs = listOf(
        stringResource(R.string.tab_artesanias),
        stringResource(R.string.tab_gastronomia),
        stringResource(R.string.tab_festividades)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        ModernHeader(
            title = stringResource(R.string.para_tu_viaje_title),
            icon = Icons.Default.Luggage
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
                0 -> ArtesaniasTab(viewModel = sitiosViewModel, onArtesaniaClick = onArtesaniaClick)
                1 -> GastronomiaTab(viewModel = infoViewModel)
                2 -> FestividadesTab(viewModel = infoViewModel)
            }
        }
    }
}

@Composable
fun EmergenciasTab(viewModel: InfoViewModel) {
    val contactos by viewModel.contactosEmergencia.collectAsState()
    val context = LocalContext.current

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = stringResource(R.string.emergency_number),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = stringResource(R.string.call_911),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }

        items(contactos) { contacto ->
            EmergenciaCard(
                contacto = contacto,
                onClick = { IntentHelper.openDialer(context, contacto.telefono) }
            )
        }
    }
}

@Composable
fun EmergenciaCard(
    contacto: ContactoEmergencia,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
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
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = getIconoEmergencia(contacto.icono),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = contacto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = contacto.telefono,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = contacto.descripcion,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = "Llamar",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun TransporteTab(viewModel: InfoViewModel) {
    val transportes by viewModel.transportes.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(transportes) { transporte ->
            TransporteCard(transporte = transporte)
        }
    }
}

@Composable
fun TransporteCard(transporte: Transporte) {
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = getIconoTransporte(transporte.tipo),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = transporte.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = transporte.costo,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = transporte.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoChip(
                    icon = Icons.Default.Schedule,
                    text = transporte.horarios
                )
            }

            if (transporte.telefono != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { IntentHelper.openDialer(context, transporte.telefono) },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Llamar",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = transporte.telefono,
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
fun ArtesaniasTab(
    viewModel: SitiosViewModel,
    onArtesaniaClick: (Int) -> Unit
) {
    val artesanias by viewModel.artesanias.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(artesanias) { artesania ->
            ArtesaniaCard(
                artesania = artesania,
                onClick = { onArtesaniaClick(artesania.id) }
            )
        }
    }
}

@Composable
fun ArtesaniaCard(
    artesania: Artesania,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") artesania.nombre else artesania.nombreEn
    val descripcion = if (currentLanguage == "es") artesania.descripcion else artesania.descripcionEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .fillMaxHeight()
            ) {
                Image(
                    painter = painterResource(id = artesania.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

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
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Text(
                            text = artesania.municipioOrigen,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun InfoChip(icon: ImageVector, text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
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
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

fun getIconoEmergencia(tipo: TipoEmergencia): ImageVector {
    return when (tipo) {
        TipoEmergencia.POLICIA -> Icons.Default.Shield
        TipoEmergencia.BOMBEROS -> Icons.Default.Fireplace
        TipoEmergencia.AMBULANCIA, TipoEmergencia.CRUZ_ROJA -> Icons.Default.LocalHospital
        TipoEmergencia.PROTECCION_CIVIL -> Icons.Default.Security
        TipoEmergencia.TURISMO -> Icons.Default.Info
        TipoEmergencia.HOSPITAL -> Icons.Default.MedicalServices
        TipoEmergencia.GUARDIA_COSTERA -> Icons.Default.DirectionsBoat
    }
}

fun getIconoTransporte(tipo: TipoTransporte): ImageVector {
    return when (tipo) {
        TipoTransporte.AUTOBUS -> Icons.Default.DirectionsBus
        TipoTransporte.TAXI -> Icons.Default.LocalTaxi
        TipoTransporte.COLECTIVO -> Icons.Default.DirectionsTransit
        TipoTransporte.BICICLETA -> Icons.Default.DirectionsBike
        TipoTransporte.FERRY -> Icons.Default.DirectionsBoat
        TipoTransporte.RENTA_AUTO -> Icons.Default.DirectionsCar
    }
}

@Composable
fun GastronomiaTab(viewModel: InfoViewModel) {
    val platosTipicos by viewModel.platosTipicos.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = stringResource(R.string.gastronomia_header),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = stringResource(R.string.gastronomia_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            HorizontalDivider()
        }

        items(platosTipicos) { plato ->
            PlatoTipicoCard(plato = plato)
        }
    }
}

@Composable
fun PlatoTipicoCard(plato: PlatoTipico) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") plato.nombre else plato.nombreEn
    val descripcion = if (currentLanguage == "es") plato.descripcion else plato.descripcionEn
    val ingredientes = if (currentLanguage == "es") plato.ingredientesPrincipales else plato.ingredientesPrincipalesEn

    val categoriaText = when (plato.categoria) {
        com.rodrigogz.campechemagico.data.model.CategoriaGastronomica.PLATO_FUERTE -> stringResource(R.string.categoria_plato_fuerte)
        com.rodrigogz.campechemagico.data.model.CategoriaGastronomica.POSTRE -> stringResource(R.string.categoria_postre)
        com.rodrigogz.campechemagico.data.model.CategoriaGastronomica.BEBIDA -> stringResource(R.string.categoria_bebida)
        com.rodrigogz.campechemagico.data.model.CategoriaGastronomica.ENTRADA -> stringResource(R.string.categoria_entrada)
        com.rodrigogz.campechemagico.data.model.CategoriaGastronomica.ANTOJITO -> stringResource(R.string.categoria_antojito)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Imagen del plato
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Image(
                    painter = painterResource(id = plato.imagenRes),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Badge de categoría
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = categoriaText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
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
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Ingredientes
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Restaurant,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.ingredientes_principales),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ingredientes.take(3).forEach { ingrediente ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = ingrediente,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun FestividadesTab(viewModel: InfoViewModel) {
    val festividades by viewModel.festividades.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = stringResource(R.string.festividades_header),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = stringResource(R.string.festividades_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            HorizontalDivider()
        }

        items(festividades) { festividad ->
            FestividadCard(festividad = festividad)
        }
    }
}

@Composable
fun FestividadCard(festividad: Festividad) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") festividad.nombre else festividad.nombreEn
    val descripcion = if (currentLanguage == "es") festividad.descripcion else festividad.descripcionEn
    val fecha = if (currentLanguage == "es") festividad.fecha else festividad.fechaEn
    val duracion = if (currentLanguage == "es") festividad.duracion else festividad.duracionEn
    val ubicacion = if (currentLanguage == "es") festividad.ubicacionPrincipal else festividad.ubicacionPrincipalEn
    val actividades = if (currentLanguage == "es") festividad.actividades else festividad.actividadesEn

    val importanciaText = when (festividad.importancia) {
        ImportanciaFestividad.INTERNACIONAL -> stringResource(R.string.importancia_internacional)
        ImportanciaFestividad.NACIONAL -> stringResource(R.string.importancia_nacional)
        ImportanciaFestividad.ESTATAL -> stringResource(R.string.importancia_estatal)
        ImportanciaFestividad.LOCAL -> stringResource(R.string.importancia_local)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Imagen principal
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Image(
                    painter = painterResource(id = festividad.imagenes.firstOrNull() ?: R.drawable.banner_home_campeche),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Badge de importancia
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = when (festividad.importancia) {
                        ImportanciaFestividad.INTERNACIONAL -> MaterialTheme.colorScheme.primaryContainer
                        ImportanciaFestividad.NACIONAL -> MaterialTheme.colorScheme.secondaryContainer
                        ImportanciaFestividad.ESTATAL -> MaterialTheme.colorScheme.tertiaryContainer
                        ImportanciaFestividad.LOCAL -> MaterialTheme.colorScheme.surfaceVariant
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = when (festividad.importancia) {
                                ImportanciaFestividad.INTERNACIONAL -> Icons.Default.Public
                                ImportanciaFestividad.NACIONAL -> Icons.Default.Flag
                                ImportanciaFestividad.ESTATAL -> Icons.Default.LocationCity
                                ImportanciaFestividad.LOCAL -> Icons.Default.Place
                            },
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = when (festividad.importancia) {
                                ImportanciaFestividad.INTERNACIONAL -> MaterialTheme.colorScheme.onPrimaryContainer
                                ImportanciaFestividad.NACIONAL -> MaterialTheme.colorScheme.onSecondaryContainer
                                ImportanciaFestividad.ESTATAL -> MaterialTheme.colorScheme.onTertiaryContainer
                                ImportanciaFestividad.LOCAL -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = importanciaText,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = when (festividad.importancia) {
                                ImportanciaFestividad.INTERNACIONAL -> MaterialTheme.colorScheme.onPrimaryContainer
                                ImportanciaFestividad.NACIONAL -> MaterialTheme.colorScheme.onSecondaryContainer
                                ImportanciaFestividad.ESTATAL -> MaterialTheme.colorScheme.onTertiaryContainer
                                ImportanciaFestividad.LOCAL -> MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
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

                // Fecha y ubicación
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = fecha,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = duracion,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = ubicacion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Actividades
                Text(
                    text = stringResource(R.string.actividades_principales),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    actividades.take(4).forEach { actividad ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = actividad,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (actividades.size > 4) {
                        Text(
                            text = stringResource(R.string.more_activities, actividades.size - 4),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(start = 22.dp)
                        )
                    }
                }
            }
        }
    }
}
