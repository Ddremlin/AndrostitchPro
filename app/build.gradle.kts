plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.ddremlin.androstitchpro"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ddremlin.androstitchpro"
        minSdk = 26
        targetSdk = 35
        versionCode = 12
        versionName = "0.6.0"
    }

    // Постоянный ключ для тестовых сборок: каждая новая APK ставится поверх старой без удаления.
    // Для Google Play нужен отдельный секретный ключ, его в репозиторий класть нельзя.
    signingConfigs {
        create("dev") {
            storeFile = rootProject.file("keystore/stitchpad-dev.jks")
            storePassword = "stitchpad"
            keyAlias = "stitchpad"
            keyPassword = "stitchpad"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("dev")
        }
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // Release собирается без подписи: F-Droid подписывает своим ключом,
            // для Google Play подпишите своим секретным ключом.
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs += listOf(
            "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api",
            "-opt-in=androidx.compose.foundation.ExperimentalFoundationApi",
        )
    }
    buildFeatures { compose = true }

    // F-Droid требует не встраивать в APK зашифрованный блок со списком зависимостей
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}

dependencies {
    val bom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(bom)
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
