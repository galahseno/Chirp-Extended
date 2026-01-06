plugins {
    alias(libs.plugins.convention.cmp.feature)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlin.stdlib)

            implementation(projects.core.domain)
            implementation(projects.feature.chat.domain)

            implementation(libs.material3.adaptive.layout)
            implementation(libs.material3.adaptive.navigation)
            implementation(libs.jetbrains.compose.backhandler)
            implementation(libs.kotlinx.datetime)
            implementation(libs.jetbrains.lifecycle.compose)

            implementation(compose.components.uiToolingPreview)
            implementation(compose.components.resources)
        }
    }
}