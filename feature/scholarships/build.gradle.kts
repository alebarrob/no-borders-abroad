plugins {
    alias(libs.plugins.nobordersabroad.feature.navigation)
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
    implementation(project(":core:di"))
    implementation(project(":core:ui"))
    implementation(libs.androidx.lifecycle.runtime.compose)

    testImplementation(project(":core:testing"))
}
