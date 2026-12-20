plugins {
    java
    id("com.gradleup.shadow") version "9.6.1"
    id("com.diffplug.spotless") version "8.12.0"
    id("net.kyori.indra.licenser.spotless") version "4.1.0"
}

group = "dev.padow"
version = "1.2.0"

java {
    sourceCompatibility = JavaVersion.toVersion(11)
    targetCompatibility = JavaVersion.toVersion(11)

    disableAutoTargetJvm()
}

indraSpotlessLicenser {
    licenseHeaderFile(project.file("LICENSE.head"))
    newLine(true)
}

spotless {
    java {
        palantirJavaFormat("2.103.0")
    }
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://nexus.scarsz.me/content/groups/public/")
    maven("https://repo.tcoded.com/releases")
    maven("https://repo.okaeri.cloud/releases")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.277-stable")
    compileOnly("com.discordsrv:discordsrv:1.30.5")
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    implementation("org.bstats:bstats-bukkit:3.2.1")
    implementation("eu.okaeri:okaeri-configs-yaml-bukkit:6.1.0-beta.4")
    implementation("eu.okaeri:okaeri-configs-toml-jackson:6.1.0-beta.4")
    implementation("com.cjcrafter:foliascheduler:0.8.0")
    implementation("com.github.ben-manes.caffeine:caffeine:3.3.1")
}

tasks {
    processResources {
        filesMatching("plugin.yml") {
            expand("version" to version)
        }
    }

    build {
        dependsOn(shadowJar)
    }

    shadowJar {
        mergeServiceFiles()
        archiveClassifier.set("")

        relocate("org.bstats", "dev.padow.discordsrvoauth.relocated.bstats")
        relocate("eu.okaeri", "dev.padow.discordsrvoauth.relocated.okaeri")
        relocate("com.fasterxml", "dev.padow.discordsrvoauth.relocated.fasterxml")
        relocate("com.cjcrafter.foliascheduler", "dev.padow.discordsrvoauth.relocated.foliascheduler")
        relocate("com.github.benmanes.caffeine", "dev.padow.discordsrvoauth.relocated.caffeine")

        exclude("META-INF/**")

        minimize {
            exclude(dependency("com.cjcrafter:foliascheduler:.*"))
        }
    }
}
