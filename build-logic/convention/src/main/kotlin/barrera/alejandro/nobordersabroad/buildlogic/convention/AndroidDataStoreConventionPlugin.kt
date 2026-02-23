package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidDataStoreConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-data-store-preferences").orElseThrow().get()
            )
        }
    }
}