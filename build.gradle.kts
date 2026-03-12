// MyBackpackApp/build.gradle.kts

plugins {
    // This is optional if you use Kotlin DSL
    kotlin("jvm") version "1.9.0" apply false
    id("com.android.application") version "8.1.1" apply false
}

buildscript {
    // Only include classpath for Gradle plugins here
    dependencies {
        classpath("com.android.tools.build:gradle:8.1.1")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0")
    }
}

// No repositories block here! Gradle 8+ prefers repositories in settings.gradle.kts
allprojects {
    // Do not declare repositories here; it will fail in Gradle 8+
}