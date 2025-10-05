plugins {
    // Android Application
    alias(libs.plugins.android.application)

    // Kotlin Android
    alias(libs.plugins.kotlin.android)

    // Hilt Plugin
    alias(libs.plugins.hilt)
    kotlin("kapt")

    alias(libs.plugins.kotlin.compose.compiler)
}

android {
    namespace = "com.santosh.vedamandir"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.santosh.vedamandir"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

//    composeOptions {
//        kotlinCompilerExtensionVersion = libs.versions.composeCompiler.get()
//    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

// build.gradle.kts (App Module)

dependencies {
    // --- Compose Dependencies ---
    // Use the BOM to manage all Compose library versions
    implementation(platform(libs.compose.bom))

    // Core Compose UI, Material 3, and Activity integration
    implementation(libs.compose.ui)
    implementation(libs.compose.material3)
    implementation(libs.compose.activity)

    // Debug and Tooling
    debugImplementation(libs.compose.tooling)
    implementation(libs.compose.preview)

    // Navigation
    implementation(libs.navigation.compose)

    // --- Hilt (Dependency Injection) ---
    // The main Hilt Android library
    implementation(libs.hilt.android)
    // The annotation processor for Hilt
    kapt(libs.hilt.compiler)
    // Integration with Compose Navigation
    implementation(libs.hilt.navigation.compose)

    // --- Networking (Retrofit & OkHttp) ---
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)

    // --- Local Persistence (Room) ---
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    // The annotation processor for Room
    kapt(libs.room.compiler)

    // --- Firebase ---
    // Use the BOM to manage all Firebase library versions
    implementation(platform(libs.firebase.bom))
    // Add specific Firebase dependencies
    implementation(libs.firebase.analytics)
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)

    // --- Testing Dependencies ---
    // Standard JUnit for unit tests
    testImplementation(libs.junit)

    // AndroidX JUnit for instrumentation tests
    androidTestImplementation(libs.androidx.junit)
    // Espresso for UI instrumentation tests
    androidTestImplementation(libs.espresso.core)


}

apply(plugin = "com.google.gms.google-services")
