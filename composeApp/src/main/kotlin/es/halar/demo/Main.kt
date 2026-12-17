package es.halar.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import es.halar.componentes.SelectorCantidad

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "SelectorCantidad · demo") {
        MaterialTheme {
            Surface {
                DemostracionSelectorCantidad()
            }
        }
    }
}

@Composable
private fun DemostracionSelectorCantidad() {
    var cantidad by remember { mutableStateOf(1) }

    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SelectorCantidad", style = MaterialTheme.typography.titleLarge)
        SelectorCantidad(
            cantidad = cantidad,
            onCambio = { cantidad = it },
            min = 0,
            max = 10
        )
        Text(
            text = "Cantidad: $cantidad (mín. 0, máx. 10)",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
