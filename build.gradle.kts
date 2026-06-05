plugins {
    kotlin("jvm") version "2.2.21"

    `java-library`
    `maven-publish`

//    id("io.spring.dependency-management") version "1.1.7"
}

group = "sindat.pet_projects.ytbank"
version = "0.0.1-SNAPSHOT"
description = "util_lib"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
    withJavadocJar()
    withSourcesJar()
}

repositories {
    mavenCentral()
}



dependencies {
//    compileOnly(platform("org.springframework.boot:spring-boot-dependencies:4.0.5")) todo оптимизировать compileOnly, implementation, api
//    compileOnly("org.springframework.boot:spring-boot-starter-webmvc")
    api(platform("org.springframework.boot:spring-boot-dependencies:4.0.5"))
    api("org.springframework.boot:spring-boot-starter-webmvc")
    api("org.mindrot:jbcrypt:0.4")
    api("org.springframework.boot:spring-boot-starter-validation")
    api("org.springframework.boot:spring-boot-starter-data-jpa")


    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/DmitriyKulebakin/ytbank_util_lib")
            credentials {
                username = System.getenv("GPR_USER") ?: "USERNAME"
                password = System.getenv("GPR_TOKEN") ?: ""
            }
        }
    }
}
