plugins {
    alias(libs.plugins.nobordersabroad.android.library)
    alias(libs.plugins.nobordersabroad.android.room)
    alias(libs.plugins.nobordersabroad.android.data.store)
    alias(libs.plugins.nobordersabroad.hilt)
    alias(libs.plugins.nobordersabroad.unit.tests)
    alias(libs.plugins.nobordersabroad.android.tests)
}

android {
    namespace = "barrera.alejandro.nobordersabroad.data"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.firestore)
    testImplementation(project(":core:testing"))
    androidTestImplementation(project(":core:testing"))
}
