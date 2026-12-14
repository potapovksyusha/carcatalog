plugins {
    id("com.android.application")
    // Строку с kotlin.android мы убрали, так как в новых версиях Kotlin встроен по умолчанию!
}

android {
    namespace = "com.example.carcatalog"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.carcatalog"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true   // Включает ViewBinding для генерации классов биндинга
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// Настройка компилятора Kotlin (встроенного)
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}