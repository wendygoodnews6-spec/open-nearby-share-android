plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "org.opennearby.share"
    compileSdk = 34

    defaultConfig {
        applicationId = "org.opennearby.share"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility =
            JavaVersion.VERSION_17
        targetCompatibility =
            JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(
        "com.google.protobuf:protobuf-javalite:3.25.3") 
      implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")  )
}
