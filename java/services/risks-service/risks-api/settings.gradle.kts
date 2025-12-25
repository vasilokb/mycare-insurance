pluginManagement {
    repositories {
        maven {
            url "https://nexus.astondevs.ru/repository/MyCare-maven/"
            isAllowInsecureProtocol true
            credentials {
                username = providers.gradleProperty("nexusUsername").getOrNull()
                password = providers.gradleProperty("nexusPassword").getOrNull()
            }
        }
    }
}
rootProject.name = "risks-api"

