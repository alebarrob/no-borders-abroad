plugins {
    alias(libs.plugins.nobordersabroad.jvm.library)
    alias(libs.plugins.nobordersabroad.unit.tests)
}

dependencies {
    api(libs.kotlinx.coroutines.core)
    testImplementation(project(":core:testing"))
}
