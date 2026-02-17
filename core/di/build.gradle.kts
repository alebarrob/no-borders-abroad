plugins {
    alias(libs.plugins.nobordersabroad.android.library)
    alias(libs.plugins.nobordersabroad.hilt)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.di"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:data"))
}