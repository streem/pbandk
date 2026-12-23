plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.guava:guava:33.7.2-jre")
}

kotlin {
    jvmToolchain(17)
}