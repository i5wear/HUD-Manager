plugins {
    `java-library`
}

java {
    withSourcesJar()
    version = libs.versions.project.get()
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks.named<Jar>("jar") {
    from(file("LICENSE"))
    subprojects.forEach { from(it.sourceSets.main.get().output) }
}

tasks.named<Jar>("sourcesJar") {
    from(file("LICENSE"))
    subprojects.forEach { from(it.sourceSets.main.get().allSource) }
}