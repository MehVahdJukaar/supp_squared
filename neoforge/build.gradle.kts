plugins {
    id("com.possible-triangle.neoforge")
}

neoforge {
    dependOn(project(":common"))
    accessWidener(project(":common"))
}

val moonlight_version: String by extra
val supplementaries_version: String by extra

dependencies {
    modImplementation("net.mehvahdjukaar:moonlight-neoforge:${moonlight_version}")
    accessTransformers("net.mehvahdjukaar:moonlight-neoforge:${moonlight_version}")

    modImplementation("net.mehvahdjukaar:supplementaries-neoforge:${supplementaries_version}")

    modCompileOnly("curse.maven:jei-238222:9882346")

    modImplementation("curse.maven:forgified-fabric-api-889079:9195559")
    modCompileOnly("curse.maven:configured-457570:7276577")

    modCompileOnly("curse.maven:quark-243121:10608123")
    modCompileOnly("curse.maven:zeta-968868:9804404")

    modCompileOnly("curse.maven:emi-580555:8081408")

    modRuntimeOnly("curse.maven:biomes-o-plenty-220318:8288121")
    modRuntimeOnly("curse.maven:terrablender-neoforge-940057:6054947")
    modRuntimeOnly("curse.maven:glitchcore-955399:8109792")

    implementation("org.jetbrains:annotations:26.1.0")
}

sourceSets.named("main") {
    resources.srcDir("src/generated/resources")
}

tasks.withType<JavaCompile>().configureEach {
    val docsOut = rootProject.layout.buildDirectory.dir("docsOut").get().asFile
    options.compilerArgs.add("-Acrafttweaker.processor.document.output_directory=${docsOut.absolutePath}")
    options.compilerArgs.add("-Acrafttweaker.processor.document.multi_source=true")
}
