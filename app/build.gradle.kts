plugins {

    alias(libs.plugins.android.application)

    alias(libs.plugins.ksp)

    alias(libs.plugins.hilt)
}

android {

    namespace = "com.example.mvvmapp"

    compileSdk = 37

    defaultConfig {

        applicationId = "com.example.mvvmapp"

        minSdk = 24

        targetSdk = 37

        versionCode = 1

        versionName = "1.0"
    }

    buildFeatures {

        viewBinding = true
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17

        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)

    implementation(libs.androidx.appcompat)

    implementation(libs.material)

    implementation(libs.androidx.lifecycle.viewmodel)

    implementation(libs.androidx.lifecycle.runtime)

    implementation(libs.kotlinx.coroutines)

    implementation(libs.retrofit)

    implementation(libs.retrofit.gson)

    implementation(libs.androidx.room.runtime)

    implementation(libs.androidx.room.ktx)

    ksp(libs.androidx.room.compiler)

    implementation(libs.hilt.android)

    ksp(libs.hilt.compiler)

    implementation(libs.androidx.recyclerview)

    implementation(libs.androidx.swiperefresh)

    implementation(libs.androidx.activity)
}