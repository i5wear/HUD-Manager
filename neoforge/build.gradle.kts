plugins {
    alias(libs.plugins.neoforge.dev)
}

repositories {
    maven("https://api.modrinth.com/maven/")
    maven("https://cursemaven.com/")
}

dependencies {
    neoForge.version = libs.neoforge.get().version
    implementation(rootProject.project("common"))
}

tasks.withType<ProcessResources> {
    inputs.property("version", rootProject.version)
    expand("version" to rootProject.version)
}

neoForge.mods.maybeCreate("main").apply {
    sourceSet(sourceSets.main.get())
    sourceSet(rootProject.project("common").sourceSets.main.get())
}

neoForge.runs.maybeCreate("client").apply {
    client()
    ideName = "NeoForge Client"
    gameDirectory = file("run/client")
}

neoForge.runs.maybeCreate("server").apply {
    server()
    ideName = "NeoForge Server"
    gameDirectory = file("run/server")
}