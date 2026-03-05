package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")
            pluginManager.apply("org.jlleitschuh.gradle.ktlint")

            extensions.findByType(LibraryExtension::class.java)?.apply {
                compileSdk = 36

                defaultConfig {
                    minSdk = 24
                    consumerProguardFiles("consumer-rules.pro")
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                    isCoreLibraryDesugaringEnabled = true
                }
            }

            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-core-ktx").orElseThrow().get()
            )
            dependencies.add(
                "coreLibraryDesugaring",
                libs.findLibrary("desugar-jdk-libs").get()
            )
        }
    }
}