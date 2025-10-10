pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    plugins {
        id("com.android.application") version "8.12.3"
        id("com.android.library") version "8.12.3"
        kotlin("android") version "2.2.20"
        id("org.jetbrains.kotlin.plugin.compose") version "2.2.20"
        id("com.google.devtools.ksp") version "2.2.20-2.0.4" // matches Kotlin
        id("com.google.dagger.hilt.android") version "2.57.2"
        kotlin("plugin.serialization") version "2.2.20"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "E2SI"
include(":app")
