plugins {
    id("com.android.application")
}

android {
    namespace = "id.mykiw.leotown"
    compileSdk = 34

    defaultConfig {
        applicationId = "id.mykiw.leotown"
        minSdk = 24
        targetSdk = 34
        versionCode = 3
        versionName = "0.3.0"
    }

    signingConfigs {
        create("release") {
            storeFile = file("../keystore/kodekota-release.jks")
            storePassword = System.getenv("KODEKOTA_STORE_PASSWORD") ?: "kodekota2026"
            keyAlias = "kodekota"
            keyPassword = System.getenv("KODEKOTA_KEY_PASSWORD") ?: "kodekota2026"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isDebuggable = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
