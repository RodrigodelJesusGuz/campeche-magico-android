package com.rodrigogz.campechemagico.ui.screens.onboarding

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Cafeteria
import com.rodrigogz.campechemagico.data.model.Hotel
import com.rodrigogz.campechemagico.data.model.Restaurante
import com.rodrigogz.campechemagico.data.repository.*
import com.rodrigogz.campechemagico.utils.IntentHelper

/**
 * Pantalla 4 del Onboarding: Recomendaciones
 * Muestra recomendaciones basadas en la asistencia solicitada
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationsScreen(
    assistanceType: AssistanceType,
    municipalityId: String,
    onContinue: () -> Unit
) {
    val context = LocalContext.current

    // Instanciar repositorios
    val restauranteRepository = RestauranteRepository()
    val taxiRepository = TaxiRepository()
    val eventoRepository = EventoRepository()
    val sitioRepository = SitioRepository()

    // Recopilar datos de Flow (deben estar fuera del LazyColumn)
    val sitiosTaxi by taxiRepository.getSitiosTaxi().collectAsState(initial = emptyList())
    val appsTransporte by taxiRepository.getAppsTransporte().collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (assistanceType) {
                            AssistanceType.HOTEL -> stringResource(R.string.onboarding_hotels_title)
                            AssistanceType.DINNER -> stringResource(R.string.onboarding_restaurants_title)
                            AssistanceType.CAFE -> stringResource(R.string.onboarding_cafes_title)
                            AssistanceType.TAXI -> stringResource(R.string.onboarding_taxis_title)
                            AssistanceType.ACTIVITIES -> stringResource(R.string.onboarding_activities_title)
                            else -> ""
                        }
                    )
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Subtítulo con municipio
            item {
                val municipalityName = OnboardingRepository.getMunicipalityOptions()
                    .find { it.id == municipalityId }?.let { stringResource(it.nameResId) } ?: ""

                Text(
                    text = when (assistanceType) {
                        AssistanceType.HOTEL -> stringResource(R.string.onboarding_hotels_subtitle, municipalityName)
                        AssistanceType.DINNER -> stringResource(R.string.onboarding_restaurants_subtitle, municipalityName)
                        AssistanceType.CAFE -> stringResource(R.string.onboarding_cafes_subtitle, municipalityName)
                        AssistanceType.TAXI -> stringResource(R.string.onboarding_taxis_subtitle, municipalityName)
                        AssistanceType.ACTIVITIES -> stringResource(R.string.onboarding_activities_subtitle, municipalityName)
                        else -> ""
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Contenido según tipo de asistencia
            when (assistanceType) {
                AssistanceType.HOTEL -> {
                    val hoteles = HotelRepository.getHotelesByMunicipio(municipalityId)
                    items(hoteles) { hotel ->
                        HotelCard(hotel = hotel, context = context)
                    }
                }
                AssistanceType.DINNER -> {
                    val restaurantes = restauranteRepository.getRestaurantesByMunicipio(municipalityId)
                    items(restaurantes.take(5)) { restaurante ->
                        RestauranteCard(restaurante = restaurante, context = context)
                    }
                }
                AssistanceType.CAFE -> {
                    val cafeterias = CafeteriaRepository.getCafeteriasByMunicipio(municipalityId)
                    items(cafeterias) { cafeteria ->
                        CafeteriaCard(cafeteria = cafeteria, context = context)
                    }
                }
                AssistanceType.TAXI -> {
                    items(sitiosTaxi.take(5)) { sitio ->
                        TaxiSitioCard(sitio = sitio, context = context)
                    }

                    item {
                        Text(
                            text = stringResource(R.string.onboarding_taxi_apps_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )
                    }

                    items(appsTransporte) { app ->
                        AppTransporteCard(app = app)
                    }
                }
                AssistanceType.ACTIVITIES -> {
                    val eventos = eventoRepository.getAllEventos().take(3)
                    item {
                        Text(
                            text = stringResource(R.string.onboarding_upcoming_events),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                    items(eventos) { evento ->
                        EventoCard(evento = evento)
                    }

                    item {
                        Text(
                            text = stringResource(R.string.onboarding_points_of_interest),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )
                    }

                    val sitios = sitioRepository.getAllSitios().take(3)
                    items(sitios) { sitio ->
                        SitioCard(sitio = sitio, context = context)
                    }
                }
                else -> {}
            }

            // Botón continuar
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        text = stringResource(R.string.onboarding_continue),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun HotelCard(hotel: Hotel, context: Context) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = hotel.imagenRes),
                contentDescription = hotel.nombre,
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = hotel.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${hotel.calificacion}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when (hotel.priceRange) {
                                "low" -> stringResource(R.string.onboarding_price_low)
                                "medium" -> stringResource(R.string.onboarding_price_medium)
                                else -> stringResource(R.string.onboarding_price_high)
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (hotel.latitud != null && hotel.longitud != null) {
                        FilledTonalButton(
                            onClick = {
                                IntentHelper.openGoogleMaps(context, hotel.latitud, hotel.longitud, hotel.nombre, hotel.googleMapsUrl)
                            },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stringResource(R.string.onboarding_hotel_view_location),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }

                    if (hotel.telefono != null) {
                        FilledTonalButton(
                            onClick = {
                                IntentHelper.openDialer(context, hotel.telefono)
                            },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Call,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stringResource(R.string.onboarding_hotel_call),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RestauranteCard(restaurante: Restaurante, context: Context) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = restaurante.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = restaurante.tipo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${restaurante.calificacion}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            Image(
                painter = painterResource(id = restaurante.imagenRes),
                contentDescription = restaurante.nombre,
                modifier = Modifier
                    .size(80.dp),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun CafeteriaCard(cafeteria: Cafeteria, context: Context) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cafeteria.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = cafeteria.tipo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${cafeteria.calificacion}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (cafeteria.priceRange) {
                            "low" -> stringResource(R.string.onboarding_price_low)
                            "medium" -> stringResource(R.string.onboarding_price_medium)
                            else -> stringResource(R.string.onboarding_price_high)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Image(
                painter = painterResource(id = cafeteria.imagenRes),
                contentDescription = cafeteria.nombre,
                modifier = Modifier
                    .size(80.dp),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun TaxiSitioCard(sitio: com.rodrigogz.campechemagico.data.model.SitioTaxi, context: Context) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = sitio.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = sitio.ubicacion ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            FilledTonalButton(
                onClick = { IntentHelper.openDialer(context, sitio.telefono) }
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(stringResource(R.string.llamar))
            }
        }
    }
}

@Composable
private fun AppTransporteCard(app: com.rodrigogz.campechemagico.data.model.AppTransporte) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = when (app.nombre) {
                    "Uber" -> "🚗"
                    "DiDi" -> "🚕"
                    "InDriver" -> "🚙"
                    else -> "🚖"
                },
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column {
                Text(
                    text = app.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = app.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EventoCard(evento: com.rodrigogz.campechemagico.data.model.Evento) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = evento.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = evento.fecha,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = evento.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun SitioCard(sitio: com.rodrigogz.campechemagico.data.model.Sitio, context: Context) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = sitio.imagenes.firstOrNull(),
                contentDescription = sitio.nombre,
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = sitio.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = sitio.descripcionBreve.take(60) + "...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                FilledTonalButton(
                    onClick = {
                        IntentHelper.openGoogleMaps(context, sitio.latitud, sitio.longitud, sitio.nombre)
                    },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = stringResource(R.string.view_on_map),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}
