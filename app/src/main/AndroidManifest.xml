import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ghad.blur"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ghad.blur"
        minSdk = 26
        targetSdk = 36
        versionCode = 2
        versionName = "0.2"

        buildConfigField("String", "GHAD_API_BASE_URL", "\"\"")
        buildConfigField("String", "DEFAULT_BACKEND_URL", "\"\"")
        buildConfigField("float", "DEFAULT_MIN_CONFIDENCE", "0.45f")
        buildConfigField("boolean", "DEFAULT_BLUR_ON_ERROR", "true")
        buildConfigField("long", "CAPTURE_INTERVAL_MS", "900L")
        buildConfigField("long", "OVERLAY_HOLD_MS", "1600L")
        buildConfigField("int", "MAX_CAPTURE_WIDTH_PX", "640")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}
