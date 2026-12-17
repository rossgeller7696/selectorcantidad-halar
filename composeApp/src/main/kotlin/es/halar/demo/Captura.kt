package es.halar.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import es.halar.componentes.SelectorCantidad
import org.jetbrains.skia.EncodedImageFormat
import java.io.File

fun main(args: Array<String>) {
    val salida = File(args.firstOrNull() ?: "docs/captura-selector-cantidad.png")
    val escena = ImageComposeScene(width = 560 * 2, height = 400 * 2, density = Density(2f)) {
        MaterialTheme {
            Column(
                modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("SelectorCantidad", style = MaterialTheme.typography.titleLarge)
                SelectorCantidad(cantidad = 2, onCambio = {}, min = 0, max = 10)
                SelectorCantidad(cantidad = 0, onCambio = {}, min = 0, max = 10)
                SelectorCantidad(cantidad = 10, onCambio = {}, min = 0, max = 10)
                SelectorCantidad(cantidad = 3, onCambio = {}, min = 0, max = 10, habilitado = false)
            }
        }
    }
    val imagen = escena.render()
    salida.parentFile?.mkdirs()
    salida.writeBytes(imagen.encodeToData(EncodedImageFormat.PNG)!!.bytes)
    escena.close()
}
