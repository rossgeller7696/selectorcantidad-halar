package es.halar.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Selector de cantidad con botones «−» y «+» y el número en el centro.
 *
 * No guarda estado: la cantidad actual llega en [cantidad] y cada pulsación avisa con
 * [onCambio] del nuevo valor, siempre dentro de [min]..[max]. El botón «−» se desactiva
 * al llegar a [min] y el «+» al llegar a [max]. Los colores, la tipografía y la forma
 * salen de `MaterialTheme`, así que se adapta al tema de la app que lo use.
 *
 * @param cantidad cantidad actual; si llega fuera de [min]..[max] se muestra ajustada al rango.
 * @param onCambio se llama con la nueva cantidad al pulsar «−» o «+».
 * @param modifier modificador aplicado al contenedor.
 * @param min valor mínimo permitido.
 * @param max valor máximo permitido.
 * @param habilitado `false` para desactivar los dos botones.
 * @param contentDescriptionQuitar texto accesible del botón «−».
 * @param contentDescriptionAnadir texto accesible del botón «+».
 */
@Composable
public fun SelectorCantidad(
    cantidad: Int,
    onCambio: (Int) -> Unit,
    modifier: Modifier = Modifier,
    min: Int = 0,
    max: Int = Int.MAX_VALUE,
    habilitado: Boolean = true,
    contentDescriptionQuitar: String = "Quitar una unidad",
    contentDescriptionAnadir: String = "Añadir una unidad"
) {
    require(min <= max) { "El mínimo ($min) no puede ser mayor que el máximo ($max)" }

    val cantidadActual = cantidad.coerceIn(min, max)
    val coloresBoton = IconButtonDefaults.iconButtonColors(
        contentColor = MaterialTheme.colorScheme.primary,
        disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
    )

    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = { onCambio((cantidadActual - 1).coerceAtLeast(min)) },
                enabled = habilitado && cantidadActual > min,
                modifier = Modifier.size(48.dp),
                colors = coloresBoton
            ) {
                Text(
                    text = "−",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clearAndSetSemantics { contentDescription = contentDescriptionQuitar }
                )
            }

            Text(
                text = cantidadActual.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(min = 40.dp)
            )

            IconButton(
                onClick = { onCambio((cantidadActual + 1).coerceAtMost(max)) },
                enabled = habilitado && cantidadActual < max,
                modifier = Modifier.size(48.dp),
                colors = coloresBoton
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clearAndSetSemantics { contentDescription = contentDescriptionAnadir }
                )
            }
        }
    }
}

@Preview(name = "SelectorCantidad: normal, mínimo, máximo y deshabilitado")
@Composable
private fun SelectorCantidadPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Uso normal
            SelectorCantidad(cantidad = 2, onCambio = {}, min = 0, max = 10)
            // En el mínimo: «−» desactivado
            SelectorCantidad(cantidad = 0, onCambio = {}, min = 0, max = 10)
            // En el máximo: «+» desactivado
            SelectorCantidad(cantidad = 10, onCambio = {}, min = 0, max = 10)
            // Deshabilitado entero
            SelectorCantidad(cantidad = 3, onCambio = {}, min = 0, max = 10, habilitado = false)
        }
    }
}
