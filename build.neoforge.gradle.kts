plugins {
    id("net.neoforged.moddev") version "2.0.147"
    id("neoforge-mutex")
}

version = "${property("mod.version")}+${sc.current.version}"
base.archivesName = "${property("mod.id") as String}-neoforge"

val minecraftApi = if (sc.current.parsed >= "26.1") "modern" else "legacy"
sourceSets.main.get().java.srcDirs(
    rootProject.file("src/neoforge/java"),
    rootProject.file("src/mc/$minecraftApi/java"),
    rootProject.file("src/neoforge/$minecraftApi/java")
)
sourceSets.main.get().resources.srcDir(rootProject.file("src/mc/$minecraftApi/resources"))
sourceSets.main.get().java.srcDir(rootProject.file(
    if (sc.current.parsed >= "26.3") "src/mc/loot-modern/java" else "src/mc/loot-legacy/java"
))

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
    sc.current.parsed >= "1.17" -> JavaVersion.VERSION_16
    else -> JavaVersion.VERSION_1_8
}

repositories {
    /**
     * Restricts dependency search of the given [groups] to the [maven URL][url],
     * improving the setup speed.
     */
    fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
        forRepository { maven(url) { name = alias } }
        filter { groups.forEach(::includeGroup) }
    }
    strictMaven("https://www.cursemaven.com", "CurseForge", "curse.maven")
    strictMaven("https://api.modrinth.com/maven", "Modrinth", "maven.modrinth")
}

dependencies {
    implementation("maven.modrinth:yacl:${property("deps.yacl")}")
}

neoForge {
    version = property("deps.neo_loader") as String

    mods {
        register("yo_bombs") {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        register("client") {
            gameDirectory = rootProject.file(providers.gradleProperty("mod.runDirectory").getOrElse("run/${sc.current.project}"))
            client()
        }

        register("server") {
            gameDirectory = rootProject.file(providers.gradleProperty("mod.runDirectory").getOrElse("run/${sc.current.project}"))
            server()
        }
    }
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava

    toolchain {
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

tasks {
    processResources {
        fun MutableMap<String, String>.register(key: String, value: String) {
            inputs.property(key, value)
            set(key, value)
        }

        val props = buildMap {
            register("id", sc.properties["mod.id"])
            register("name", sc.properties["mod.name"])
            register("version", sc.properties["mod.version"])
            register("minecraft", sc.properties["mod.mc_compat"])
            register("neo_loader", sc.properties.getOrNull<String>("deps.neo_min") ?: sc.properties["deps.neo_loader"])
        }

        filesMatching("META-INF/neoforge.mods.toml") { expand(props) }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }

        exclude("fabric.mod.json", "*.ct", "*.classtweaker")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    // Includes the license file in the built mod
    withType<Jar> {
        val name = project.property("mod.id")
        inputs.property("mod_id", name)
        from("../../LICENSE") { rename { "$it-$name" } }
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds mod jars and copies results to `build/libs/{mod version}/`"

        inputs.property("version", project.property("mod.version"))
        from(jar.flatMap { it.archiveFile }, named<Jar>("sourcesJar").flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
    }
}

// Bundle the matching release without putting client classes on the server classpath.
tasks.processResources {
    from(rootProject.file("libs/yo_telemetry/${project.name}"))
    from(rootProject.file("libs/yo_telemetry/metadata"))
}
