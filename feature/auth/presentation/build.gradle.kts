plugins {
    alias(libs.plugins.convention.cmp.feature)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlin.stdlib)

            implementation(projects.core.domain)
            implementation(projects.feature.auth.domain)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.components.resources)
            implementation(libs.jetbrains.lifecycle.compose)
            implementation(libs.bundles.koin.common)
        }
    }
}