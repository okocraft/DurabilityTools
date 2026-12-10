plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://jitpack.io")
    maven("https://repo.helpch.at/releases/")
}

paperPlugin {
    paper(libs.platform.paper)
    jarName = "DurabilityTools-${project.version}"
}

dependencies {
    compileOnly(libs.vaultapi) {
        exclude(group = "org.bukkit", module = "bukkit")
    }
    compileOnly(libs.placeholderapi)
    testImplementation(libs.placeholderapi)
}
