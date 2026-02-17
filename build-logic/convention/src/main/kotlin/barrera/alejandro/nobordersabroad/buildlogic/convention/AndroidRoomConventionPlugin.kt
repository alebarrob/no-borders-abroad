package barrera.alejandro.nobordersabroad.buildlogic.convention

import androidx.room.gradle.RoomExtension
import barrera.alejandro.nobordersabroad.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidRoomConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("androidx.room")
            pluginManager.apply("com.google.devtools.ksp")

            extensions.configure<RoomExtension> {
                schemaDirectory("$projectDir/schemas")
            }

            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-room-runtime").orElseThrow().get()
            )
            dependencies.add(
                "implementation",
                libs.findLibrary("androidx-room-ktx").orElseThrow().get()
            )
            dependencies.add(
                "ksp",
                libs.findLibrary("androidx-room-compiler").orElseThrow().get()
            )
        }
    }
}