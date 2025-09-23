plugins {
    java
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val javaFxVersion = "20.0.2"

dependencies {
    implementation("org.openjfx:javafx-base:$javaFxVersion:mac-aarch64")
    implementation("org.openjfx:javafx-graphics:$javaFxVersion:mac-aarch64")
    implementation("org.openjfx:javafx-controls:$javaFxVersion:mac-aarch64")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}



application {
    mainClass.set("com.example.Main")
    applicationDefaultJvmArgs = listOf(
        "--module-path", configurations.runtimeClasspath.get().asPath,
        "--add-modules", "javafx.controls,javafx.graphics,javafx.base"
    )


}

tasks.test {
    useJUnitPlatform()
}
