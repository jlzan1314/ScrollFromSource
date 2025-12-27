plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "1.9.22"
    id("org.jetbrains.intellij.platform") version "2.10.5"
}

group = "luonq"
version = "1.1.4"

java {
    sourceSets {
        main {
            java.srcDirs("src")
            resources.srcDirs(".")
            resources.include("META-INF/**")
        }
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://maven.aliyun.com/repository/public") }
    maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        jetbrainsRuntime()
        intellijIdeaCommunity("2024.3.3")
        pluginVerifier()
        zipSigner()
    }
}

tasks {
    buildSearchableOptions {
        enabled = false
    }
    prepareJarSearchableOptions {
        enabled = false
    }
    
    withType<JavaCompile> {
        sourceCompatibility = "21"
        targetCompatibility = "21"
    }
    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "21"
    }

    patchPluginXml {
        sinceBuild.set("243.0")
        untilBuild.set("253.*")
        pluginId.set("luonq.ScrollFromSource")
        pluginDescription.set("""
            Set the keyboard shortcut to the function of "Scroll From Source" in Project Panel.<br>
            <br>
            You can set the special shortcut by yourself to all OS(Window/Linux/Mac)<br>
            <br>
            Default shortcut is Command+Control+S for Mac.<br>
        """.trimIndent())
        changeNotes.set("""
            <p>1.1.4:</p>
            <ul>
                <li>Update to support IntelliJ IDEA 2024.3.x</li>
            </ul>
        """.trimIndent())
    }

    signPlugin {
        certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        privateKey.set(System.getenv("PRIVATE_KEY"))
        password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }

    publishPlugin {
        token.set(System.getenv("PUBLISH_TOKEN"))
        channels.set(listOf("stable"))
    }
}