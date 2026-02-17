package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project

class UnitTestsConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            dependencies.add(
                "testImplementation",
                libs.findLibrary("junit").orElseThrow().get()
            )
        }
    }
}
