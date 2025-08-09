plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "dennis.kariuki.milk_collectors"
    compileSdk = 36

    defaultConfig {
        applicationId = "dennis.kariuki.milk_collectors"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation.runtime.ktx)
    implementation(libs.androidx.foundation.layout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    // CameraX
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)

// ML Kit for QR/Barcode Scanning
    implementation(libs.barcode.scanning)

// Biometric Authentication
    implementation(libs.androidx.biometric)

// Jetpack Navigation
    implementation(libs.androidx.navigation.compose)

// Jetpack Compose (if not already included)
    implementation(libs.androidx.activity.compose.v182)
    implementation(libs.ui)
    implementation(libs.material3)
    implementation(libs.ui.tooling.preview)
    implementation(libs.barcode.scanning.v1720)
    debugImplementation(libs.ui.tooling)
    implementation(libs.okhttp)
    implementation(libs.json)
    implementation(libs.retrofit)
    implementation(libs.converter.scalars)
    implementation(libs.retrofit.v290)
    implementation(libs.zxing.android.embedded)
    implementation(libs.converter.scalars.v290)


// Lifecycle for camera binding
    implementation(libs.androidx.lifecycle.runtime.ktx.v262)
    implementation(libs.androidx.material.icons.extended)

// Kotlin coroutines
    implementation(libs.kotlinx.coroutines.android)

}