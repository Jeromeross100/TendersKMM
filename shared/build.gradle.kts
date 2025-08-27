plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    jvmToolchain(17)

    androidTarget()
    iosArm64()
    iosX64()
    iosSimulatorArm64()

    // Creates appleMain / appleTest and wires ios* to them
    targetHierarchy.default()

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.ktor.client.logging)
                implementation(libs.kotlinx.serialization.json)
                implementation(libs.koin.core)
            }
        }
        val commonTest by getting {
            dependencies { implementation(kotlin("test")) } // or libs.kotlin.test
        }

        val androidMain by getting {
            dependencies { implementation(libs.ktor.client.okhttp) }
        }

        //  Use appleMain here (not iosMain)
        val appleMain by getting {
            dependencies { implementation(libs.ktor.client.darwin) }
        }
    }
}

android {
    namespace = "com.example.shared"
    compileSdk = 35
    defaultConfig { minSdk = 24 }
}
