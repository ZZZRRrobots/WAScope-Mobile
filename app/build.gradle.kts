plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "dev.ztiger.wascope"
    compileSdk = 35

    defaultConfig {
        applicationId = "dev.ztiger.wascope"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
