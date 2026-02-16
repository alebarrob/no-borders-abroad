package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project

class HiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.google.devtools.ksp")
            pluginManager.apply("com.google.dagger.hilt.android")

            dependencies.add(
                "implementation",
                libs.findLibrary("hilt-android").orElseThrow().get()
            )
            dependencies.add(
                "ksp",
                libs.findLibrary("hilt-compiler").orElseThrow().get()
            )
        }
    }
}