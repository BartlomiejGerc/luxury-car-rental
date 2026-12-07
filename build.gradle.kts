plugins {
    kotlin("jvm") version "2.4.10"

    id("org.jetbrains.dokka") version "2.2.0"
    application

    jacoco

    id("org.jlleitschuh.gradle.ktlint") version "14.0.1"
}

group = "ie.setu"
version = "2.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    // Source: https://mvnrepository.com/artifact/io.github.oshai/kotlin-logging-jvm
    implementation("io.github.oshai:kotlin-logging-jvm:8.0.4")
    // Source: https://mvnrepository.com/artifact/org.slf4j/slf4j-simple
    implementation("org.slf4j:slf4j-simple:2.0.18")
    implementation("tools.jackson.core:jackson-databind:3.1.4")
    implementation("tools.jackson.module:jackson-module-kotlin:3.1.4")
    implementation("tools.jackson.dataformat:jackson-dataformat-xml:3.1.4")
    implementation("org.jetbrains.dokka:dokka-gradle-plugin:2.2.0")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "MainKt"
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(sourceSets.main.get().output)
    dependsOn(configurations.runtimeClasspath)
    from({
        configurations.runtimeClasspath
            .get()
            .filter { it.name.endsWith("jar") }
            .map { zipTree(it) }
    })
}
tasks.register<Zip>("packageRelease") {
    dependsOn("jar", "test", "jacocoTestReport", "dokkaGenerateHtml")

    archiveFileName.set("luxury-car-rental-${project.version}.zip")
    destinationDirectory.set(layout.buildDirectory.dir("release"))

    from(tasks.jar) {
        into("application")
    }

    from(layout.buildDirectory.dir("dokka/html")) {
        into("documentation")
    }

    from(layout.buildDirectory.dir("reports/tests")) {
        into("test-results")
    }

    from(layout.buildDirectory.dir("reports/jacoco")) {
        into("coverage")
    }

    from("README.md")
}
