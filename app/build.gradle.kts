plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.mecaroid.studentportal"
    compileSdk {
        version = preview("CinnamonBun")
    }

    defaultConfig {
        applicationId = "com.mecaroid.studentportal"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "2023.02.12"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        viewBinding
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
    buildFeatures {
        viewBinding = true
    }
    ndkVersion = "29.0.14206865"
    buildToolsVersion = "37.0.0 rc1"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}