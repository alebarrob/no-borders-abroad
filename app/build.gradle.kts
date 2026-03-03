plugins {
    alias(libs.plugins.nobordersabroad.android.application)
    alias(libs.plugins.nobordersabroad.android.compose)
    alias(libs.plugins.nobordersabroad.hilt)
    alias(libs.plugins.nobordersabroad.android.tests)
}

android {
    namespace = "barrera.alejandro.nobordersabroad"

    defaultConfig {
        applicationId = "barrera.alejandro.nobordersabroad"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "barrera.alejandro.nobordersabroad.HiltTestRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(project(":feature:scholarships"))
    implementation(project(":core:ui"))
    implementation(project(":core:di"))
    implementation(project(":core:domain"))
    implementation(libs.androidx.hilt.work)
    implementation(libs.work.manager)
    implementation(libs.androidx.material3.adaptive)
    ksp(libs.androidx.hilt.compiler)

    testImplementation(project(":core:testing"))
    androidTestImplementation(project(":core:testing"))
}