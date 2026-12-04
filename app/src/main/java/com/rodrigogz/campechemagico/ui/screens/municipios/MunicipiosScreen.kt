package com.rodrigogz.campechemagico.ui.screens.municipios

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.rodrigogz.campechemagico.R
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rodrigogz.campechemagico.utils.LocaleHelper
import coil.compose.rememberAsyncImagePainter
import com.rodrigogz.campechemagico.data.model.Municipio
import com.rodrigogz.campechemagico.ui.components.ModernHeader
import com.rodrigogz.campechemagico.ui.viewmodel.MunicipiosViewModel

@Composable
fun MunicipiosScreen(
    viewModel: MunicipiosViewModel = viewModel(),
    onMunicipioClick: (Int) -> Unit = {}
) {
    val municipios by viewModel.municipios.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        ModernHeader(
            title = stringResource(R.string.municipios_title),
            icon = Icons.Default.Explore
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(municipios) { municipio ->
                MunicipioCard(
                    municipio = municipio,
                    onClick = { onMunicipioClick(municipio.id) }
                )
            }
        }
    }
}

@Composable
fun MunicipioCard(
    municipio: Municipio,
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val nombre = if (currentLanguage == "es") municipio.nombre else municipio.nombreEn
    val descripcion = if (currentLanguage == "es") municipio.descripcion else municipio.descripcionEn

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Image section
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .fillMaxHeight()
            ) {
                Image(
                    painter = painterResource(municipio.imagenRes),
                    contentDescription = nombre,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            // Content section
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = nombre,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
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
