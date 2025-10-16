plugins {
    id("org.springframework.boot") version "3.5.5"
    id("io.spring.dependency-management") version "1.1.7"
    java
}

group = "org.adcb.adapter"
version = "1.0.0"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    // mavenCentral()
    maven { url = uri("https://repo.spring.io/release") }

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
    implementation(project(":adapter-gateway-service"))
    implementation(project(":adapter-commons"))
    implementation(project(":adapter-spi"))

    // Spring Boot WebFlux starter
    // implementation(platform("org.springframework.boot:spring-boot-dependencies:3.5.5"))
    implementation("org.springframework.boot:spring-boot-starter-webflux") {
        exclude(group = "io.netty", module = "netty-resolver-dns-native-macos")
        exclude(group = "io.netty", module = "netty-transport-native-epoll")
    }

    // Core Spring Boot starter (commented)
    // implementation("org.springframework.boot:spring-boot-starter")

    // Spring configuration processor
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")

    // Testing libraries (commented)
    // testImplementation("org.junit.jupiter:junit-jupiter")
    // testImplementation("org.springframework.boot:spring-boot-starter-test")
    // testImplementation("org.mockito:mockito-core:5.12.0")
    // testImplementation("org.mockito:mockito-junit-jupiter:5.17.0")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

// Uncomment to enable JAR build if needed
// tasks.jar {
//     enabled = true
// }