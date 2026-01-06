import com.seno.chirp.convention.compose
import com.seno.chirp.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.invoke
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class CmpFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.seno.convention.cmp.library")
            }

            extensions.configure<KotlinMultiplatformExtension> {
                sourceSets {
                    commonMain.dependencies {
                        implementation(this@with.project(":core:presentation"))
                        implementation(this@with.project(":core:designsystem"))

                        implementation(this@with.dependencies.platform(libs.findLibrary("koin-bom").get()))
                        implementation(libs.findLibrary("koin-compose").get())
                        implementation(libs.findLibrary("koin-compose-viewmodel").get())

                        implementation(compose.runtime)

                        implementation(libs.findLibrary("jetbrains-compose-viewmodel").get())
                        implementation(libs.findLibrary("jetbrains-lifecycle-viewmodel").get())

                        implementation(libs.findLibrary("jetbrains-lifecycle-viewmodel-savedstate").get())
                        implementation(libs.findLibrary("jetbrains-savedstate").get())
                        implementation(libs.findLibrary("jetbrains-bundle").get())
                        implementation(libs.findLibrary("jetbrains-compose-navigation").get())
                    }

                    androidMain.dependencies {
                        implementation(this@with.dependencies.platform(libs.findLibrary("koin-bom").get()))

                        implementation(libs.findLibrary("koin-android").get())
                        implementation(libs.findLibrary("koin-androidx-compose").get())
                        implementation(libs.findLibrary("koin-androidx-navigation").get())
                        implementation(libs.findLibrary("koin-core-viewmodel").get())
                    }
                }
            }
         }
    }
}