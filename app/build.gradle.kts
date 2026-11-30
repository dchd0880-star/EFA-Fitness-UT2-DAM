plugins {
    id("com.android.application")
}

android {
    namespace = "com.efa.fitness"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.efa.fitness"
        minSdk = 24
        targetSdk = 35
        versionCode = 2
        versionName = "1.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
