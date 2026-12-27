plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

kotlin.sourceSets.named("main") {
    kotlin.srcDir("../../buildSrc/src/main/kotlin")
    kotlin.include("ai/belalbox/build/GenerateStringsTask.kt", "ai/belalbox/build/StrictJson.kt",
        "ai/belalbox/build/ReleaseConfig.kt")
}
