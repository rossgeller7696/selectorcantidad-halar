import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":componentes"))
    implementation(compose.desktop.currentOs)
    implementation(libs.compose.material3)
}

compose.desktop {
    application {
        mainClass = "es.halar.demo.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Dmg, TargetFormat.Deb)
            packageName = "es.halar.demo"
            packageVersion = "1.0.0"
        }
    }
}

tasks.register<JavaExec>("capturar") {
    group = "documentation"
    description = "Genera docs/captura-selector-cantidad.png sin abrir ninguna ventana."
    mainClass.set("es.halar.demo.CapturaKt")
    classpath = sourceSets["main"].runtimeClasspath
    workingDir = rootProject.projectDir
    args("docs/captura-selector-cantidad.png")
}
