import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    `maven-publish`
}

group = "es.halar"
version = "1.0.0"

kotlin {
    explicitApi()

    jvm()
    android {
        namespace = "es.halar.componentes"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }

    sourceSets.commonMain.dependencies {
        implementation(libs.compose.runtime)
        implementation(libs.compose.foundation)
        implementation(libs.compose.material3)
        implementation(libs.compose.ui)
        implementation(libs.compose.uiToolingPreview)
    }
}

// Para publicar en GitHub Packages: descomenta, pon tu usuario/repositorio y configura
// gpr.user y gpr.key en C:\Users\<usuario>\.gradle\gradle.properties.
// publishing {
//     repositories {
//         maven {
//             name = "GitHubPackages"
//             url = uri("https://maven.pkg.github.com/USUARIO/selectorcantidad-halar")
//             credentials {
//                 username = providers.gradleProperty("gpr.user").orNull
//                 password = providers.gradleProperty("gpr.key").orNull
//             }
//         }
//     }
// }
