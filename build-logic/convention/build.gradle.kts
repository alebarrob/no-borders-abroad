plugins {
    `kotlin-dsl`
}

group = "barrera.alejandro.nobordersabroad.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
    compileOnly(libs.ktlint.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("applicationConvention") {
            id = "nobordersabroad.android.application"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidApplicationConventionPlugin"
        }

        register("androidLibraryConvention") {
            id = "nobordersabroad.android.library"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidLibraryConventionPlugin"
        }

        register("featureConvention") {
            id = "nobordersabroad.feature"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.FeatureConventionPlugin"
        }

        register("featureNavigationConvention") {
            id = "nobordersabroad.feature.navigation"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.FeatureNavigationConventionPlugin"
        }

        register("jvmLibraryConvention") {
            id = "nobordersabroad.jvm.library"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.JvmLibraryConventionPlugin"
        }

        register("composeConvention") {
            id = "nobordersabroad.android.compose"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidComposeConventionPlugin"
        }

        register("roomConvention") {
            id = "nobordersabroad.android.room"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidRoomConventionPlugin"
        }

        register("hiltConvention") {
            id = "nobordersabroad.hilt"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.HiltConventionPlugin"
        }

        register("unitTests") {
            id = "nobordersabroad.unit.tests"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.UnitTestsConventionPlugin"
        }

        register("androidTests") {
            id = "nobordersabroad.android.tests"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidTestsConventionPlugin"
        }

        register("dataStore") {
            id = "nobordersabroad.android.data.store"
            implementationClass = "barrera.alejandro.nobordersabroad.buildlogic.convention.AndroidDataStoreConventionPlugin"
        }
    }
}