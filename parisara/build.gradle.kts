// Root build file
plugins {
    // This allows you to use the same versions across projects
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}
