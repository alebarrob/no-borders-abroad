plugins {
    alias(libs.plugins.nobordersabroad.android.library)
    alias(libs.plugins.nobordersabroad.hilt)
    alias(libs.plugins.nobordersabroad.android.room)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.di"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:data"))
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.firestore)
}
