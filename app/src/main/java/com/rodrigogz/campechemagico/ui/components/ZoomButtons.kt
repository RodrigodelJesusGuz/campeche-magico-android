package com.rodrigogz.campechemagico.ui.components

import android.widget.Toast
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rodrigogz.campechemagico.R
import com.rodrigogz.campechemagico.ui.theme.TextSizeManager

/**
 * Componente reutilizable de botones de zoom (A+ / A-)
 * para ajustar el tamaño del texto en pantallas de detalle
 */
@Composable
fun ZoomButtons(
    modifier: Modifier = Modifier,
    showLabels: Boolean = false
) {
    val context = LocalContext.current
    val currentLevel by TextSizeManager.currentLevel.collectAsState()

    // Strings para feedback
    val textIncreased = stringResource(R.string.text_increased)
    val textDecreased = stringResource(R.string.text_decreased)
    val maxSizeReached = stringResource(R.string.max_size_reached)
    val minSizeReached = stringResource(R.string.min_size_reached)

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón A- (Reducir)
        IconButton(
            onClick = {
                val decreased = TextSizeManager.decreaseTextSize(context)
                if (decreased) {
                    Toast.makeText(context, textDecreased, Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, minSizeReached, Toast.LENGTH_SHORT).show()
                }
            },
            enabled = TextSizeManager.canDecrease()
        ) {
            Icon(
                imageVector = Icons.Default.ZoomOut,
                contentDescription = stringResource(R.string.decrease_text_size),
                tint = if (TextSizeManager.canDecrease())
                    MaterialTheme.colorScheme.onSurface
                else
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        // Botón A+ (Aumentar)
        IconButton(
            onClick = {
                val increased = TextSizeManager.increaseTextSize(context)
                if (increased) {
                    Toast.makeText(context, textIncreased, Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, maxSizeReached, Toast.LENGTH_SHORT).show()
                }
            },
            enabled = TextSizeManager.canIncrease()
        ) {
            Icon(
                imageVector = Icons.Default.ZoomIn,
                contentDescription = stringResource(R.string.increase_text_size),
                tint = if (TextSizeManager.canIncrease())
                    MaterialTheme.colorScheme.onSurface
                else
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            )
        }
    }
}
