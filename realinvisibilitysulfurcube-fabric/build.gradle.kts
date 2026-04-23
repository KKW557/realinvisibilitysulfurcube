plugins {
    alias(libs.plugins.fabric.loom)
}

repositories {
    maven("https://mvn.suc.icu")
}

dependencies {
    minecraft(libs.minecraft)
    implementation(libs.fabric.loader)
    implementation(libs.fabric.api)
    implementation(libs.realinvisibility.common)
    implementation(libs.realinvisibility.fabric)
}

tasks.processResources {
    filteringCharset = "UTF-8"

    inputs.property("version", project.version)
    inputs.property("minecraft", libs.versions.minecraft.get())
    inputs.property("fabricloader", libs.versions.fabric.loader.get())
    inputs.property("realinvisibility", libs.versions.realinvisibility.fabric.get())

    filesMatching("fabric.mod.json") {
        expand(
            mapOf(
                "version" to project.version,
                "minecraft" to libs.versions.minecraft.get(),
                "fabricloader" to libs.versions.fabric.loader.get(),
                "realinvisibility" to libs.versions.realinvisibility.fabric.get()
            )
        )
    }
}