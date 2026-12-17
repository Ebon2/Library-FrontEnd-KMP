plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.kotlinPluginSerialization)
    alias(libs.plugins.android.application)
    alias(libs.plugins.openapi.generator)
}

group = "com.libraryMP"
version = "1.0-SNAPSHOT"

kotlin {
    jvm()
    androidTarget()

    sourceSets {
        commonMain {
            kotlin.srcDir("${layout.buildDirectory.get()}/generated/openapi/src/main/kotlin")
            dependencies {
                implementation(libs.bundles.ktorBundle)
                implementation(libs.bundles.koinBundle)
                implementation(libs.bundles.kotlinxEcosystem)
                implementation(libs.bundles.composeBundle)
                implementation(libs.bundles.lifecycleBundle)

                // Permite usar @Preview en código compartido (Desktop/Android) usando el paquete de JetBrains
                implementation(compose.components.uiToolingPreview)
            }
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }

        @Suppress("unused")
        val jvmMain by getting {
            dependencies {
                implementation(libs.bundles.desktopBundle)
                implementation(compose.desktop.currentOs)
            }
        }

        @Suppress("unused")
        val androidMain by getting {
            dependencies {
                implementation(libs.bundles.androidBundle)
                // Dependencia necesaria para que Android Studio renderice el canvas en Android
                implementation(libs.androidx.ui.tooling)
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-opt-in=kotlin.uuid.ExperimentalUuidApi")
    }
}

compose.desktop {
    application {
        mainClass = "com.libraryMP.DesktopMainKt"

        jvmArgs += listOf(
            "-Dskiko.renderApi=SOFTWARE",
            "--enable-native-access=ALL-UNNAMED",
        )

        nativeDistributions {
            targetFormats(
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Deb,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Dmg,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Msi,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Exe,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Pkg,
                org.jetbrains.compose.desktop.application.dsl.TargetFormat.Rpm,
            )
            packageVersion = "1.0.0"
        }
    }
}

// Configuración del SDK y compilación de Android
android {
    namespace = "com.libraryMP"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.libraryMP"
        minSdk = 24
        //noinspection OldTargetApi
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/INDEX.LIST"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

openApiGenerate {
    generatorName.set("kotlin")

    inputSpec.set("$rootDir/openapi/openapi.yaml")
    outputDir.set("${layout.buildDirectory.get()}/generated/openapi")

    apiPackage.set("com.libraryMP.api")
    modelPackage.set("com.libraryMP.model")

    configOptions.set(
        mapOf(
            "library" to "multiplatform",
            "dateLibrary" to "kotlinx-datetime",
            "useCoroutines" to "true"
        )
    )
}


tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask<*>>().configureEach {
    dependsOn("openApiGenerate")
}