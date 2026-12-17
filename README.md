# SelectorCantidad · componente reutilizable (equipo HALAR)

Librería Kotlin Multiplatform + Compose Multiplatform con el componente **`SelectorCantidad`**:
botones «−» y «+» con la cantidad en el centro, rango mínimo/máximo, estado elevado y
accesibilidad. Se publica como `es.halar:componentes:1.0.0` y se puede añadir a cualquier
proyecto Kotlin Multiplatform (Android + escritorio) con una línea de Gradle.

## Contenido del repositorio

```text
SelectorCantidad-HALAR/
├── componentes/                                              ← la librería (módulo publicado)
│   ├── build.gradle.kts                                      group es.halar, version 1.0.0, maven-publish
│   ├── CHANGELOG.md
│   └── src/commonMain/kotlin/es/halar/componentes/
│       └── SelectorCantidad.kt                               componente + @Preview
├── composeApp/                                               ← app de ejemplo que usa la librería
│   └── src/main/kotlin/es/halar/demo/Main.kt
├── gradle/libs.versions.toml
├── settings.gradle.kts
└── README.md
```

## Captura

![SelectorCantidad en la app de ejemplo](docs/captura-selector-cantidad.png)

## `SelectorCantidad`

```kotlin
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import es.halar.componentes.SelectorCantidad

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

### Cómo cumple la guía de componentes

- **Independiente de la marca:** colores (`MaterialTheme.colorScheme`), tipografía
  (`MaterialTheme.typography`) y forma (`MaterialTheme.shapes.extraLarge`) salen del tema de
  quien lo use; no hay colores ni constantes de la app.
- **Sin lógica de negocio (stateless):** no guarda estado ni conoce ViewModel ni repositorio.
  Recibe `cantidad` y avisa con `onCambio` (elevación del estado).
- **API clara:** primero obligatorios (`cantidad`, `onCambio`), luego `modifier` y después los
  opcionales con valores por defecto; `modifier` se usa como base.
- **Visibilidad:** `explicitApi()` en el módulo; solo `SelectorCantidad` es `public`, el resto
  (preview y detalles) es `private`.
- **Multiplataforma:** todo en `commonMain`; sin `android.*`, `java.*` ni `LocalContext`.
  Dependencias: solo Compose (runtime, foundation, material3, ui y ui-tooling-preview).
- **Accesible y documentado:** KDoc en el componente, botones con `contentDescription`
  (`clearAndSetSemantics`), rol de botón y estado deshabilitado que aporta `IconButton`,
  zonas táctiles de 48 dp, y llega con una función `@Preview` con variantes (normal, mínimo,
  máximo y deshabilitado).
- **Validación:** `require(min <= max)` lanza `IllegalArgumentException` si el rango es inválido.

## Probar en la app de ejemplo

```powershell
.\gradlew.bat :composeApp:run
```

Abre una ventana con `SelectorCantidad` en rango 0..10: los botones se desactivan al llegar a
los extremos y el texto de abajo muestra la cantidad actual.

Para regenerar la captura de este README sin abrir ninguna ventana:

```powershell
.\gradlew.bat :composeApp:capturar
```

## Publicar

### En local (`mavenLocal`)

```powershell
.\gradlew.bat :componentes:publishToMavenLocal
```

Genera las tres publicaciones en `C:\Users\<usuario>\.m2\repository\es\halar\`:

| Publicación | Contenido |
|---|---|
| `es.halar:componentes:1.0.0` | Raíz multiplataforma (la que se pone en Gradle) |
| `es.halar:componentes-jvm:1.0.0` | `.jar` para escritorio |
| `es.halar:componentes-android:1.0.0` | `.aar` para Android |

### En GitHub Packages (para compartir con la clase)

1. Crea un repositorio en GitHub (por ejemplo `selectorcantidad-halar`) y sube el proyecto.
2. Crea un token en GitHub › Settings › Developer settings › Personal access tokens ›
   Tokens (classic) con permisos `write:packages` y `read:packages`.
3. Guarda el token fuera del código, en `C:\Users\<usuario>\.gradle\gradle.properties`:

   ```properties
   gpr.user=TU_USUARIO_DE_GITHUB
   gpr.key=ghp_xxxxxxxxxxxxxxxxxxxx
   ```

4. Descomenta el bloque `publishing { repositories { maven { name = "GitHubPackages" ... } } }`
   del final de `componentes/build.gradle.kts` y pon tu usuario y repositorio en la URL.
5. Publica:

   ```powershell
   .\gradlew.bat :componentes:publishAllPublicationsToGitHubPackagesRepository
   ```

   La librería aparece en la página del repositorio de GitHub, en *Packages*.

## Importar en otro proyecto

### A) Desde `mavenLocal` (mismo ordenador)

En `settings.gradle.kts` del otro proyecto, dentro de `dependencyResolutionManagement { repositories { ... } }`:

```kotlin
mavenLocal()
```

Y en el `build.gradle.kts` de la app (`commonMain.dependencies` si es KMP, o `dependencies` si es JVM):

```kotlin
implementation("es.halar:componentes:1.0.0")
```

### B) Desde GitHub Packages

En `settings.gradle.kts` del otro proyecto:

```kotlin
maven {
    url = uri("https://maven.pkg.github.com/USUARIO/selectorcantidad-halar")
    credentials {
        username = providers.gradleProperty("gpr.user").orNull
        password = providers.gradleProperty("gpr.key").orNull
    }
}
```

Cada persona necesita su propio token con `read:packages`. La dependencia se escribe igual:
`implementation("es.halar:componentes:1.0.0")`.

### C) Sin publicar (`includeBuild`)

Si tienes este proyecto en una carpeta del mismo ordenador, en el `settings.gradle.kts` del
otro proyecto:

```kotlin
includeBuild("../SelectorCantidad-HALAR")
```

La dependencia se escribe igual (`es.halar:componentes:1.0.0`) y Gradle compila la librería
junto al proyecto, viendo los cambios al momento.

### Usar el componente en una pantalla

```kotlin
import es.halar.componentes.SelectorCantidad

SelectorCantidad(cantidad = estado.unidades, onCambio = vm::onUnidadesCambiadas, min = 1, max = 99)
```

## Versiones

Versionado semántico `MAYOR.MENOR.PARCHE`: parche para corregir errores, menor para añadir
cosas sin romper y mayor si cambia la API y obliga a tocar el código de quien lo usa. Cada
versión se anota en [`componentes/CHANGELOG.md`](componentes/CHANGELOG.md) y se cambia
`version` en `componentes/build.gradle.kts` (o se pasa `-Pversion=…`).
