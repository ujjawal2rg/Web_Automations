plugins {
    id("java")
    id("net.serenity-bdd.serenity-gradle-plugin") version "5.4.2"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    val serenityVersion = "5.4.2"

    testImplementation("net.serenity-bdd:serenity-core:$serenityVersion")
    testImplementation("net.serenity-bdd:serenity-cucumber:$serenityVersion")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:8.0.4")
    testImplementation("org.junit.platform:junit-platform-suite:6.0.3")
    testImplementation("org.junit.jupiter:junit-jupiter:6.0.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.0.3")
}

val chromeDriverPath = providers.gradleProperty("chromedriverPath")
    .orElse(providers.environmentVariable("CHROMEDRIVER_PATH"))
    .orElse("C:\\chromedriver\\chromedriver-win64\\chromedriver.exe")

tasks.test {
    useJUnitPlatform()
    systemProperty("webdriver.chrome.driver", chromeDriverPath.get())
    finalizedBy("aggregate")
}
