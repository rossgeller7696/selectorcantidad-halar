# SelectorCantidad · componente reutilizable (equipo HALAR)

Componente **Compose Multiplatform** para cualquier proyecto **Kotlin Multiplatform** (Android +
escritorio): botones «−» y «+» con la cantidad en el centro, rango mínimo/máximo, estado elevado
y accesibilidad.

- **Módulo:** `selectorcantidad`
- **Paquete:** `es.fwirtz.componente`
- **Coordenadas (si se publica):** `es.fwirtz:selectorcantidad:1.0.0` (grupo `es.fwirtz`, nombre
  `selectorcantidad`, versión `1.0.0`)

## Estructura del repositorio

```text
selectorcantidad-halar/
├── selectorcantidad/                                        ← módulo del componente
│   ├── build.gradle.kts
│   ├── CHANGELOG.md
│   └── src/commonMain/kotlin/es/fwirtz/componente/
│       └── SelectorCantidad.kt                              componente + @Preview
├── build.gradle.kts
├── settings.gradle.kts                                      include(":selectorcantidad")
├── gradle/libs.versions.toml
├── gradle.properties
├── gradlew / gradlew.bat / gradle/wrapper/
├── docs/captura-selector-cantidad.png
└── README.md
```

## Captura

![SelectorCantidad](docs/captura-selector-cantidad.png)

## Uso

### 1. Añadir el repositorio o el módulo a tu proyecto

**Opción A — incluir el módulo** (copia la carpeta `selectorcantidad/` en la raíz de tu proyecto):

```kotlin
// settings.gradle.kts
include(":selectorcantidad")

// shared/build.gradle.kts → commonMain.dependencies
implementation(project(":selectorcantidad"))
```

**Opción B — `includeBuild`** (si tienes este repositorio clonado en el mismo ordenador):

```kotlin
// settings.gradle.kts de tu proyecto
includeBuild("../selectorcantidad-halar")

// shared/build.gradle.kts → commonMain.dependencies
implementation("es.fwirtz:selectorcantidad:1.0.0")
```

### 2. Llamar al componente en una pantalla

```kotlin
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import es.fwirtz.componente.SelectorCantidad

@Composable
fun LineaPedido() {
    var unidades by remember { mutableStateOf(1) }

    SelectorCantidad(
        cantidad = unidades,
        onCambio = { unidades = it },
        min = 0,           // por defecto 0
        max = 10           // por defecto Int.MAX_VALUE
    )
}
```

## `SelectorCantidad`

```kotlin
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
)
```

| Parámetro | Tipo | Obligatorio | Por defecto | Descripción |
|---|---|---|---|---|
| `cantidad` | `Int` | Sí | — | Cantidad actual. Si llega fuera de `min`..`max` se muestra ajustada al rango. |
| `onCambio` | `(Int) -> Unit` | Sí | — | Se llama con la nueva cantidad al pulsar «−» o «+», siempre dentro de `min`..`max`. |
| `modifier` | `Modifier` | No | `Modifier` | Se aplica al contenedor (`Surface`). |
| `min` | `Int` | No | `0` | Valor mínimo permitido. El botón «−» se desactiva al alcanzarlo. |
| `max` | `Int` | No | `Int.MAX_VALUE` | Valor máximo permitido. El botón «+» se desactiva al alcanzarlo. |
| `habilitado` | `Boolean` | No | `true` | `false` desactiva los dos botones. |
| `contentDescriptionQuitar` | `String` | No | `"Quitar una unidad"` | Texto accesible del botón «−». |
| `contentDescriptionAnadir` | `String` | No | `"Añadir una unidad"` | Texto accesible del botón «+». |

### Comportamiento

- El botón «−» se desactiva al llegar a `min` y el «+» al llegar a `max`; ambos con `habilitado = false`.
- `require(min <= max)` lanza `IllegalArgumentException` si el rango es inválido.
- No guarda estado propio ni conoce ViewModel ni repositorio: recibe `cantidad` y avisa con `onCambio`.

## Checklist del componente

- **Usa los colores del tema:** `MaterialTheme.colorScheme` (superficie, contenido, primario),
  `MaterialTheme.typography` y `MaterialTheme.shapes.extraLarge`; sin colores de la app.
- **`modifier: Modifier = Modifier`:** primero los obligatorios, después `modifier` y luego los
  opcionales con valor por defecto; `modifier` se usa como base.
- **Sin estado propio (stateless):** elevación del estado con `cantidad` + `onCambio`.
- **Multiplataforma:** todo en `commonMain`; sin `android.*`, `java.*` ni `LocalContext`.
- **Visibilidad:** `explicitApi()` en el módulo; solo `SelectorCantidad` es `public`, el resto es
  `private`.
- **KDoc y `@Preview`:** KDoc en el componente público y una función `@Preview` con variantes
  (normal, mínimo, máximo y deshabilitado).
- **Accesibilidad:** botones con `contentDescription` (`clearAndSetSemantics`), rol de botón y
  estado deshabilitado que aporta `IconButton`, zonas táctiles de 48 dp.
- **README con ejemplo de uso:** este archivo.

## Compilar el módulo

```powershell
.\gradlew.bat :selectorcantidad:compileKotlinJvm
```

## Versiones

Versionado semántico `MAYOR.MENOR.PARCHE` (parche para corregir errores, menor para añadir
cosas sin romper y mayor si cambia la API). Cada versión se anota en
[`selectorcantidad/CHANGELOG.md`](selectorcantidad/CHANGELOG.md) y se cambia `version` en
`selectorcantidad/build.gradle.kts`.
