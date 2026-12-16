plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.gradle.shadow)
    // alias(libs.plugins.run.paper)
}

kotlin {
    jvmToolchain { JavaLanguageVersion.of(25) }
}
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

dependencies {   
    compileOnly(libs.paper.api)
    compileOnly(libs.placeholderapi)
    implementation(libs.adventure.api)
}

group = "dev.mingull.core"
version = "1.0.0"