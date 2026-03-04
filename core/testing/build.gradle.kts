plugins {
    alias(libs.plugins.nobordersabroad.android.library)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.testing"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:data"))
    implementation(libs.kotlinx.coroutines.core)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.firestore)
}