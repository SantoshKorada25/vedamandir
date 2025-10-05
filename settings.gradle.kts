pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }

//    plugins {
//        id("com.android.application") version libs.versions.agp.get()
//        id("com.android.library") version libs.versions.agp.get()
//        id("org.jetbrains.kotlin.android") version libs.versions.kotlin.get()
//        id("com.google.dagger.hilt.android") version libs.versions.hilt.get()
//    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }

}

rootProject.name = "vedamandir"
include(":app")
