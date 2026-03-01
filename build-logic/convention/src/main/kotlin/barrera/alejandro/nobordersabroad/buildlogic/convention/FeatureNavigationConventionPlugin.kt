package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class FeatureNavigationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("nobordersabroad.feature")
            pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

            dependencies {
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
                    libs.findLibrary("kotlinx-serialization-core").orElseThrow().get()
                )
                dependencies.add(
                    "implementation",
                    libs.findLibrary("androidx-hilt-navigation-compose").orElseThrow().get()
                )
                dependencies.add(
                    "implementation",
                    libs.findLibrary("androidx-material3-adaptive").orElseThrow().get()
                )
                dependencies.add(
                    "implementation",
                    libs.findLibrary("androidx-material3-adaptive-navigation3").orElseThrow().get()
                )
            }
        }
    }
}