plugins {
    alias(libs.plugins.nobordersabroad.jvm.library)
}

dependencies {
    implementation(project(":core:domain"))
}
