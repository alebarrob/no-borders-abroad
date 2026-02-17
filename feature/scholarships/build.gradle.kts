plugins {
    alias(libs.plugins.nobordersabroad.android.library)
    alias(libs.plugins.nobordersabroad.android.compose)
    alias(libs.plugins.nobordersabroad.hilt)
    alias(libs.plugins.nobordersabroad.unit.tests)
    alias(libs.plugins.nobordersabroad.android.tests)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.feature.scholarships"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(libs.androidx.hilt.navigation.compose)
}