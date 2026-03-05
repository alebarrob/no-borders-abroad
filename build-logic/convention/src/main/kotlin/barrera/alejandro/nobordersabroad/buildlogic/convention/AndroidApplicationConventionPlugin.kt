package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.application")
            pluginManager.apply("com.google.gms.google-services")
            pluginManager.apply("com.google.firebase.crashlytics")
            pluginManager.apply("org.jlleitschuh.gradle.ktlint")

            extensions.findByType(ApplicationExtension::class.java)?.apply {
                compileSdk = 36

                defaultConfig {
                    minSdk = 24
                    targetSdk = 36
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                    isCoreLibraryDesugaringEnabled = true
                }
            }

            val firebaseBom = libs.findLibrary("firebase-bom").orElseThrow().get()
            val firebasePlatform = dependencies.platform(firebaseBom)

            dependencies.add("implementation", firebasePlatform)

            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-core-ktx").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-lifecycle-runtime-ktx").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-activity-compose").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-navigation3-runtime").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-navigation3-ui").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-lifecycle-viewmodel-navigation3").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("firebase-analytics").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("firebase-crashlytics").orElseThrow().get()
            )
            dependencies.add(
                "coreLibraryDesugaring",
                libs.findLibrary("desugar-jdk-libs").get()
            )
        }
    }
}