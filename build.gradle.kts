// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // TODO: Dodać pluginy po wyborze stacku przez zespół (np. KSP, Hilt, Google Services / Firebase)
}
