dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

pluginManagement {
    plugins {
        id("org.jetbrains.kotlin.jvm") version "2.2.10"

    }
}

include(":lint")
