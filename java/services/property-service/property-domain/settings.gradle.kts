pluginManagement {
    repositories {
        credentials {
            username System.getenv("NEXUS_MYCARE_USER")
            password System.getenv("NEXUS_MYCARE_PASSWD")
        }
        maven {
            url "https://nexus.astondevs.ru/repository/MyCare-maven/"
            isAllowInsecureProtocol true
        }
    }
}

rootProject.name = "property-domain"
