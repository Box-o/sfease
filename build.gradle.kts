import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    kotlin("multiplatform") version "1.9.22"
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.compose") version "1.6.0"
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions {
                jvmTarget = "1.8"
            }
        }
    }

    iosX64("ios") { // Renamed for clarity and to match framework config
        binaries.framework {
            baseName = "shared"
        }
    }
    iosArm64("iosArm64") { // Explicitly named for clarity
        binaries.framework {
            baseName = "shared_arm64" // Different name to avoid conflict if built together, or keep same if building separately
        }
    }
    iosSimulatorArm64("iosSimulatorArm64") {
        binaries.framework {
            baseName = "shared_simulator"
        }
    }

    jvm("desktop")

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material)
                implementation(compose.materialIconsExtended) // For Icons.Filled.Delete
                implementation(compose.ui)
                implementation(compose.components.resources) // For resources if needed
                implementation(compose.components.uiToolingPreview) // For @Preview
            }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
        val androidMain by getting
        val androidTest by getting
        val iosMain by getting { // Changed from creating to getting, as it's now configured by iosX64, iosArm64, etc.
            dependsOn(commonMain)
            // No need to explicitly depend on iosX64Main etc. here, it's handled by target hierarchy
        }
        val iosTest by getting { // Changed from creating to getting
            dependsOn(commonTest)
        }
        val desktopMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
            }
        }
        val desktopTest by getting
    }
}

android {
    namespace = "com.example.todoappkmp"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.todoappkmp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    // Ensure this block is present if not already
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8" // Ensure this is compatible with your Kotlin version
    }
}

compose.desktop {
    application {
        mainClass = "MainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.example.todoappkmp"
            packageVersion = "1.0.0"
        }
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"
    }
}
