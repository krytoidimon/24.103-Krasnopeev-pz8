pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
// Имя проекта по заданию: pz8_[Фамилия]_[код группы]
rootProject.name = "pz8_Familiya_Gruppa"
include(":app")
