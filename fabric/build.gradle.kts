plugins {
    alias(libs.plugins.fabric.loom)
}

repositories {
    maven("https://maven.terraformersmc.com/releases/")
    maven("https://api.modrinth.com/maven/")
    maven("https://cursemaven.com/")
}

dependencies {
    minecraft(libs.minecraft)
    implementation(libs.bundles.fabric)
    implementation(rootProject.project("common"))
}

tasks.withType<ProcessResources> {
    inputs.property("version", rootProject.version)
    expand("version" to rootProject.version)
}

loom.mods.maybeCreate("main").apply {
    sourceSet(sourceSets.main.get())
    sourceSet(rootProject.project("common").sourceSets.main.get())
}

loom.runs.maybeCreate("client").apply {
    client()
    generateRunConfig = true
    displayName = "Fabric Client"
    runDirectory = file("run/client")
}

loom.runs.maybeCreate("server").apply {
    server()
    generateRunConfig = true
    displayName = "Fabric Server"
    runDirectory = file("run/server")
}