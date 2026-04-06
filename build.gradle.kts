plugins {
    java
    id("io.qameta.allure") version "2.11.2"
    id("org.gradle.test-retry") version "1.5.10"
}

java { toolchain { languageVersion.set(JavaLanguageVersion.of(17)) } }

repositories { mavenCentral() }

dependencies {
    implementation("io.rest-assured:rest-assured:5.4.0")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.0")

    implementation("io.qameta.allure:allure-rest-assured:2.25.0")
    implementation("io.qameta.allure:allure-java-commons:2.25.0")

    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")

    implementation("org.aeonbits.owner:owner:1.0.12")

    implementation("com.github.javafaker:javafaker:1.0.2")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testImplementation("io.rest-assured:json-schema-validator:5.4.0")
    testImplementation("io.qameta.allure:allure-junit5:2.25.0")
    testImplementation("org.assertj:assertj-core:3.25.3")
}

tasks.test {
    systemProperty("file.encoding", "UTF-8")

    useJUnitPlatform()

    maxParallelForks = 2
    systemProperty("junit.jupiter.execution.parallel.enabled", "true")

    retry {
        maxRetries.set(2)
        failOnPassedAfterRetry.set(false)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

allure { version.set("2.25.0") }
