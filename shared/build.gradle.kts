plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.sqldelight)
}

kotlin {
    androidTarget {
        compilations.all {
            compilerOptions {
                jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
            }
        }
    }
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.coroutines.core)
                implementation(libs.serialization.json)
                implementation(libs.bundles.ktor)
                implementation(libs.koin.core)
                implementation(libs.multiplatform.settings)
                implementation(libs.multiplatform.settings.serialization)
                implementation(libs.sqldelight.runtime)
                implementation(libs.sqldelight.coroutines)
                implementation(libs.kotlinx.datetime)
            }
        }
        commonTest {
            dependencies {
                implementation(kotlin("test"))
                implementation(libs.coroutines.test)
                implementation(libs.turbine)
            }
        }
        androidMain {
            dependencies {
                implementation(libs.ktor.client.okhttp)
                implementation(libs.sqldelight.android.driver)
                implementation(libs.androidx.security.crypto)
            }
        }
        iosMain {
            dependencies {
                implementation(libs.ktor.client.darwin)
                implementation(libs.sqldelight.native.driver)
            }
        }
        iosSimulatorArm64Main.dependsOn(iosMain)
        iosArm64Main.dependsOn(iosMain)
        iosX64Main.dependsOn(iosMain)
        androidUnitTest {
            dependencies {
                implementation(libs.mockk)
            }
        }
    }
}

sqldelight {
    databases {
        create("WaitlistlyDb") {
            packageName.set("com.waitlistly.shared.core.db")
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/com/waitlistly/shared/core/db"))
        }
    }
}

android {
    namespace = "com.waitlistly.shared"
    compileSdk = 35
    defaultConfig {
        minSdk = 26
        buildConfigField("String", "LIB_VERSION_NAME", "\"0.1.0\"")
    }
    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    buildFeatures {
        buildConfig = true
    }
}
