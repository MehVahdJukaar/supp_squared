import org.gradle.kotlin.dsl.modCompileOnly

plugins {
    id("com.possible-triangle.fabric")
}

fabric {
    dependOn(project(":common"))
    accessWidener(project(":common"))
}

loom {
}

val moonlight_version: String by extra
val supplementaries_version: String by extra
val cloth_version: String by extra

dependencies {
    modImplementation("net.mehvahdjukaar:moonlight-fabric:${moonlight_version}")

    modImplementation("net.mehvahdjukaar:supplementaries-fabric:${supplementaries_version}")

    modImplementation("me.shedaniel.cloth:cloth-config-fabric:${cloth_version}") {
        exclude(group = "net.fabricmc.fabric-api")
    }
    modImplementation("curse.maven:yacl-667299:7437855")

    modCompileOnly("com.terraformersmc:modmenu:11.0.5") {
        exclude(module = "fabric-api")
    }

    modRuntimeOnly("maven.modrinth:frozenlib:2.2.4-mc1.21.1")
    modRuntimeOnly("maven.modrinth:wilder-wild:4.2.1-mc1.21.1")
}
