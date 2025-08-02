plugins {
    alias(libs.plugins.android.application)
        id ("com.google.gms.google-services")
}

android {
    namespace = "com.example.live1"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.live1"
        minSdk = 26
        targetSdk = 35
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation ("com.google.firebase:firebase-database:20.3.0") // проверьте актуальную версию
    implementation ("com.google.firebase:firebase-messaging:23.0.0")// для уведомлений
    implementation ("androidx.appcompat:appcompat:1.5.1")
    implementation ("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation ("com.google.firebase:firebase-database:20.3.0") // проверьте актуальную версию
    implementation ("com.google.firebase:firebase-messaging:23.0.0") // для уведомлений
    implementation ("androidx.recyclerview:recyclerview:1.2.1")
    implementation ("com.google.firebase:firebase-database:20.2.0") // или последняя версия
    implementation ("com.google.firebase:firebase-auth:21.0.1") // если используете аутентификацию
}


