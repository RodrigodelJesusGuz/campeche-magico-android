package com.rodrigogz.campechemagico.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.data.model.Cupon
import com.rodrigogz.campechemagico.data.model.TipoCupon
import com.rodrigogz.campechemagico.utils.LocaleHelper

@Composable
fun CuponModal(
    cupon: Cupon,
    isVisible: Boolean,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val currentLanguage = LocaleHelper.getLanguage(context)
    val titulo = if (currentLanguage == "es") cupon.titulo else cupon.tituloEn
    val descripcion = if (currentLanguage == "es") cupon.descripcion else cupon.descripcionEn
    val detalles = if (currentLanguage == "es") cupon.detalles else cupon.detallesEn
    val cuponColor = getCuponColor(cupon.tipo)

    AnimatedVisibility(
        visible = isVisible,
        enter = fadeIn() + scaleIn(initialScale = 0.9f),
        exit = fadeOut() + scaleOut(targetScale = 0.9f)
    ) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true,
                usePlatformDefaultWidth = false
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Header con color del tipo de cupón
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    cuponColor.copy(alpha = 0.1f),
                                    RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                                )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Botón cerrar
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Surface(
                                        modifier = Modifier.size(32.dp),
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                                        onClick = onDismiss
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = stringResource(R.string.close),
                                                tint = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Ícono grande
                                Surface(
                                    modifier = Modifier.size(80.dp),
                                    shape = CircleShape,
                                    color = cuponColor
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = getCuponIcon(cupon.icono),
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(40.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Badge de descuento prominente
                                if (cupon.descuento != null) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = cuponColor,
                                        shadowElevation = 4.dp
                                    ) {
                                        Text(
                                            text = cupon.descuento,
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Contenido principal
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Título
                            Text(
                                text = titulo,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Descripción
                            Text(
                                text = descripcion,
                                style = MaterialTheme.typography.bodyLarge,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // Código de canje (si existe)
                            if (cupon.codigo != null) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = cuponColor.copy(alpha = 0.1f)
                                    ),
                                    border = androidx.compose.foundation.BorderStroke(
                                        2.dp,
                                        cuponColor.copy(alpha = 0.3f)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.ConfirmationNumber,
                                                contentDescription = null,
                                                tint = cuponColor,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = if (currentLanguage == "es") "Código de Canje" else "Redeem Code",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = cuponColor,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.surface,
                                            border = androidx.compose.foundation.BorderStroke(
                                                1.dp,
                                                cuponColor.copy(alpha = 0.5f)
                                            )
                                        ) {
                                            Text(
                                                text = cupon.codigo,
                                                style = MaterialTheme.typography.headlineSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = cuponColor,
                                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                                                letterSpacing = 2.sp
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(20.dp))
                            }

                            // Detalles
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = if (currentLanguage == "es") "Detalles" else "Details",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = detalles,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        lineHeight = 20.sp
                                    )
                                }
                            }

                            // Válido hasta
                            if (cupon.validoHasta != null) {
                                Spacer(modifier = Modifier.height(16.dp))

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CalendarToday,
                                        contentDescription = null,
                                        tint = cuponColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (currentLanguage == "es")
                                            "Válido hasta: ${cupon.validoHasta}"
                                        else
                                            "Valid until: ${cupon.validoHasta}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = cuponColor,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Botón de acción
                            Button(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = cuponColor
                                ),
                                shape = RoundedCornerShape(16.dp),
                                elevation = ButtonDefaults.buttonElevation(
                                    defaultElevation = 4.dp,
                                    pressedElevation = 8.dp
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.got_it),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun getCuponColor(tipo: TipoCupon): Color {
    return when (tipo) {
        TipoCupon.ARTESANIA -> Color(0xFFE91E63) // Rosa
        TipoCupon.RESTAURANTE -> Color(0xFFFF5722) // Naranja
        TipoCupon.HOTEL -> Color(0xFF3F51B5) // Azul
        TipoCupon.TOUR -> Color(0xFF4CAF50) // Verde
        TipoCupon.MUSEO -> Color(0xFF9C27B0) // Morado
        TipoCupon.TRANSPORTE -> Color(0xFF00BCD4) // Cyan
        TipoCupon.EVENTO -> Color(0xFFFF9800) // Ámbar
        TipoCupon.GENERAL -> Color(0xFF607D8B) // Gris azulado
    }
}

@Composable
fun getCuponIcon(iconName: String): ImageVector {
    return when (iconName) {
        "shopping_bag" -> Icons.Default.ShoppingBag
        "restaurant" -> Icons.Default.Restaurant
        "explore" -> Icons.Default.Explore
        "hotel" -> Icons.Default.Hotel
        "account_balance" -> Icons.Default.AccountBalance
        "weekend" -> Icons.Default.Weekend
        "hiking" -> Icons.Default.Hiking
        "directions_boat" -> Icons.Default.DirectionsBoat
        "local_cafe" -> Icons.Default.LocalCafe
        "pedal_bike" -> Icons.Default.PedalBike
        "restaurant_menu" -> Icons.Default.RestaurantMenu
        "checkroom" -> Icons.Default.Checkroom
        "tram" -> Icons.Default.Tram
        "photo_camera" -> Icons.Default.PhotoCamera
        "card_giftcard" -> Icons.Default.CardGiftcard
        else -> Icons.Default.LocalOffer
    }
}
