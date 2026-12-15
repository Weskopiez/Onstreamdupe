plugins {
    id("com.android.application")
    kotlin("android")
    kotlin("kapt")
}

android {
    namespace = "com.onstream"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.onstream"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    compose {
        version("1.5.1")
        kotlinCompiler = "1.9.22"
        kotlinCompilerExtensionVersion = "1.5.1"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.lifecycle.lifecycle-viewmodel:ktx:3.3.2")
    implementation("androidx.activity:activity-ktx:1.8.2")
    implementation("androidx.compose.material3:material3:1.3.1")
    implementation("com.google.accompanist:carousel-viewpager:0.35.0")
    implementation("coil:coil-compose:2.5.0")
    debugImplementation("com.squareup.leakcanary:leakcanary-android:2.15")
    releaseImplementation("com.squareup.leakcanary:leakcanary-android-levmar:2.15")
}