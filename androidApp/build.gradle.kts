plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.android.tenderskmm.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.android.tenderskmm.android"
        minSdk = 24           // safe KMM baseline
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures { compose = true }

    packaging {
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
    }

    buildTypes {
        release { isMinifyEnabled = false }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    // --- Compose BOM must be present on every configuration using versionless Compose deps
    val composeBom = platform(libs.compose.bom)
    implementation(composeBom)
    debugImplementation(composeBom)
    testImplementation(composeBom)
    androidTestImplementation(composeBom)

    // KMM shared
    implementation(project(":shared"))

    // Compose (no explicit versions; inherit from BOM)
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.androidx.activity.compose)

    // Tooling only in debug
    debugImplementation(libs.compose.ui.tooling)

    // Koin (Android layer)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)

    // Material Components (if you use XML widgets/themes)
    implementation(libs.material)
}
