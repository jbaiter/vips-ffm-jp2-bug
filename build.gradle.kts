plugins {
    id("java")
    id("application")
    id("com.gradleup.shadow") version "9.0.2"
}

// Override the default source directory
sourceSets {
    main {
        java {
            setSrcDirs(listOf("."))
        }
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("app.photofox.vips-ffm:vips-ffm-core:1.9.0")
}

application {
    mainClass.set("VipsDebug")
}

