plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    `java-library`
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
}

group = "dev.jvmdocs.assistant"
version = "0.0.1-SNAPSHOT"
description = "jvm-docs-assistant"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
    mavenLocal()
    maven {
        url = uri("https://repo.maven.apache.org/maven2/")
    }
}

dependencies {
    implementation(platform(libs.spring.ai.bom))
    implementation(platform(libs.spring.shell.bom))

    implementation(libs.spring.boot.starter.webmvc)
    implementation(libs.spring.boot.starter.restclient)
    implementation(libs.spring.boot.starter.aspectj)
    implementation(libs.spring.boot.starter.actuator)

    implementation("org.apache.httpcomponents.client5:httpclient5")
    implementation("tools.jackson.module:jackson-module-kotlin")
    implementation("io.projectreactor.kotlin:reactor-kotlin-extensions")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")
    implementation(libs.spring.ai.tika.document.reader)

    implementation(libs.spring.ai.starter.vector.store.chroma)
    implementation(libs.spring.ai.starter.model.ollama)
    implementation(libs.spring.ai.vector.store.advisor)
    implementation(libs.spring.ai.pdf.document.reader)
    implementation(libs.spring.shell.starter)

    developmentOnly(libs.spring.boot.docker.compose)

    runtimeOnly(libs.spring.boot.devtools)
    runtimeOnly(libs.spring.ai.spring.boot.docker.compose)

    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.spring.boot.starter.webflux.test)
    testImplementation(libs.spring.boot.testcontainers)
    testImplementation("io.projectreactor:reactor-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test")
    testImplementation(libs.spring.ai.spring.boot.testcontainers)
    testImplementation(libs.spring.shell.starter.test)
    testImplementation(libs.testcontainers.chromadb)
    testImplementation(libs.testcontainers.junit.jupiter)
    testImplementation("org.wiremock:wiremock:3.4.2")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
