package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidTestsConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            extensions.findByType(ApplicationExtension::class.java)?.apply {
                defaultConfig {
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }
            }
            extensions.findByType(LibraryExtension::class.java)?.apply {
                defaultConfig {
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }
            }


            dependencies.add(
                "androidTestImplementation",
                libs.findLibrary("androidx-junit").orElseThrow().get()
            )
            dependencies.add(
                "androidTestImplementation",
                libs.findLibrary("androidx-test-runner").orElseThrow().get()
            )
            dependencies.add(
                "androidTestImplementation",
                libs.findLibrary("androidx-test-core").orElseThrow().get()
            )
            dependencies.add(
                "androidTestImplementation",
                libs.findLibrary("kotlinx-coroutines-test").orElseThrow().get()
            )
            plugins.withId("org.jetbrains.kotlin.plugin.compose") {
                dependencies.add(
                    "androidTestImplementation",
                    libs.findLibrary("androidx-compose-ui-test-junit4").orElseThrow().get()
                )
                dependencies.add(
                    "debugImplementation",
                    libs.findLibrary("androidx-compose-ui-test-manifest").orElseThrow().get()
                )
            }
            plugins.withId("com.google.dagger.hilt.android") {
                dependencies.add(
                    "androidTestImplementation",
                    libs.findLibrary("hilt-android-testing").orElseThrow().get()
                )
                dependencies.add(
                    "kspAndroidTest",
                    libs.findLibrary("hilt-compiler").orElseThrow().get()
                )
            }
        }
    }
}
