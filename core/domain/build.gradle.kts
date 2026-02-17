plugins {
    alias(libs.plugins.nobordersabroad.jvm.library)
    alias(libs.plugins.nobordersabroad.unit.tests)
}

dependencies {
    api(libs.kotlinx.coroutines.core)
    api(libs.kotlinx.datetime)
}