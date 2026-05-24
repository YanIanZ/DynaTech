plugins {
    java
    `maven-publish`
    id("com.gradleup.shadow") version "9.0.0"
}

group = "me.profelements"
version = "1.0.0"

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release = 25
}

repositories {
    mavenCentral()
    mavenLocal()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://jitpack.io")
    maven("https://repo.codemc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")
    compileOnly("com.github.slimefun:Slimefun:4.9-UNOFFICIAL")
    implementation("io.papermc:paperlib:1.0.8")
    implementation("com.github.YanIanZ.Star:star-api:v2.0.2")
    implementation("com.github.Slimefun-Addon-Community:extrautils:73e76ac")
    implementation("org.bstats:bstats-bukkit:1.8")
    compileOnly(files("lib-stubs/infinityexpansion-stub.jar"))
    compileOnly(files("lib-stubs/exoticgarden-stub.jar"))
    compileOnly(files("lib-stubs/gastronomicon-stub.jar"))
}

tasks.shadowJar {
    archiveClassifier = ""
    relocate("io.papermc.lib", "me.profelements.dynatech.libraries.paperlib")
    relocate("dev.yanianz.star", "me.profelements.dynatech.libraries.star")
    relocate("dev.j3fftw.extrautils", "me.profelements.dynatech.libraries.extrautils")
    relocate("org.bstats", "me.profelements.dynatech.libraries.bstats")
    exclude("META-INF/**")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand(mapOf("project" to project))
    }
}
