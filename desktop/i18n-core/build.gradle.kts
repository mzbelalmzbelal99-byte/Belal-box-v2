import ai.belalbox.build.GenerateStringsTask

plugins {
    kotlin("jvm")
}

val assets = rootProject.layout.projectDirectory.dir("../app/src/main/assets/i18n")
val generateStrings = tasks.register<GenerateStringsTask>("generateStrings") {
    englishJson.set(assets.file("en.json"))
    outputDir.set(layout.buildDirectory.dir("generated/i18n/kotlin"))
}

kotlin {
    jvmToolchain(21)
    sourceSets.named("main") {
        kotlin.srcDir(generateStrings.flatMap { it.outputDir })
        kotlin.srcDir("../../i18n-core/src/main/java")
        kotlin.srcDir("../../app/src/main/java/ai/belalbox/i18n")
        kotlin.srcDir("../../buildSrc/src/main/kotlin/ai/belalbox/build")
        kotlin.include("ai/belalbox/i18n/*.kt", "ProtectedTexts.kt", "StrictJson.kt")
    }
}

tasks.processResources {
    from(assets) {
        include("*.json")
        into("i18n")
    }
}
