package barrera.alejandro.nobordersabroad.buildlogic.convention

import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class FeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("nobordersabroad.android.library")

        dependencies {
            add(
                "implementation",
                libs.findLibrary("androidx-lifecycle-runtime-ktx").orElseThrow().get()
            )
        }
    }
}
