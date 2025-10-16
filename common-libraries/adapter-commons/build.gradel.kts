plugins {
    `java-library`
}

group = "org.adcb.adapter"
version = "1.0.0"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    /* mavenCentral()
    maven { url = uri("https://repo.spring.io/release") } */

    maven {
        name = "GitHubPackages"
        url = uri("https://maven.pkg.github.com/AbuDhabiCommercialBank/mobapp-backend-librepo")
        isAllowInsecureProtocol = true
        credentials {
            username = project.findProperty("gpr.user") as String? ?: System.getenv("GH_USERNAME")
            password = project.findProperty("gpr.key") as String? ?: System.getenv("GH_TOKEN")
        }
    }
}

dependencies {
    compileOnly("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.19.2")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.19.2")

    // testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.jar {
    enabled = true
}

tasks.withType<Test> {
    useJUnitPlatform()
}