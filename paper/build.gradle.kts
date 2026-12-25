plugins {
    `paper-plugin`
}

project.description = "The paper version of Pl3xMapExtras."
project.group = "${rootProject.group}"
project.version = "${rootProject.version}"

repositories {
    maven("https://oss.sonatype.org/content/repositories/snapshots/")

    maven("https://repo.glaremasters.me/repository/bloodshot/")

    maven("https://repo.essentialsx.net/snapshots/")

    maven("https://repo.essentialsx.net/releases/")

    maven("https://maven.enginehub.org/repo/")

    maven("https://repo.olziedev.com/")
}

dependencies {
    implementation(libs.fusion.paper)
    implementation(libs.metrics)

    api(project(":core"))

    compileOnly(libs.plot.bukkit)
    compileOnly(libs.plot.core)

    compileOnly(libs.essentials) {
        exclude("org.bstats", "*")
        exclude("org.spigotmc", "*")
        exclude("io.papermc.paper", "paper-api")
    }

    compileOnly(libs.griefprevention)
    compileOnly(libs.griefdefender)
    compileOnly(libs.playerwarps)
    compileOnly(libs.worldguard) {
        exclude("com.google.code.gson", "gson")
        exclude("com.google.guava", "guava")
        exclude("it.unimi.dsi", "fastutil")
    }
}

configurations.configureEach {
    resolutionStrategy.capabilitiesResolution.withCapability("org.spongepowered:configurate-core") {
        select("org.geysermc.configurate:configurate-core:4.3.0")
    }
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    shadowJar {
        listOf(
            "org.bstats"
        ).forEach {
            relocate(it, "libs.$it")
        }
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        downloadPlugins {
            modrinth("pl3xmap", libs.versions.pl3xmap.get())
            modrinth("luckperms", libs.versions.luckperms.get())
        }

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }
}