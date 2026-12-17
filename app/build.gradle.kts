plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.demo.androidtest.failunknown"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.demo.androidtest.failunknown"
        minSdk = 35
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

kotlin {
    jvmToolchain(17)
}

tasks.register("checkReleaseGate") {
    doLast {
        throw GradleException("unexpected opaque failure: code=0x9f3a")
    }
}

tasks.configureEach {
    if (name == "preReleaseBuild") {
        dependsOn("checkReleaseGate")
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
