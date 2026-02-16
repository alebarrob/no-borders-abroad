package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            extensions.findByType(ApplicationExtension::class.java)?.apply {
                buildFeatures.compose = true
            }
            extensions.findByType(LibraryExtension::class.java)?.apply {
                buildFeatures.compose = true
            }

            val bom = libs.findLibrary("androidx-compose-bom").orElseThrow().get()
            val composeBom = dependencies.platform(bom)

            dependencies.add("implementation", composeBom)
            dependencies.add("testImplementation", composeBom)
            dependencies.add("androidTestImplementation", composeBom)

            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-compose-ui").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-compose-ui-graphics").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-compose-ui-tooling-preview").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-compose-material3").orElseThrow().get()
            )
            dependencies.add(
                "debugImplementation",
                libs.findLibrary("androidx-compose-ui-tooling").orElseThrow().get()
            )
        }
    }
}