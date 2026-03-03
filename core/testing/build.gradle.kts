plugins {
    alias(libs.plugins.nobordersabroad.android.library)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.testing"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(libs.kotlinx.coroutines.core)
}