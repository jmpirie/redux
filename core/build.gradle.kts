plugins {
    id("buildsrc.convention.kotlin-jvm")
    alias(libs.plugins.kotlinPluginSerialization)
    alias(libs.plugins.kotestPlugin)
    `maven-publish`
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}

dependencies {
    implementation(libs.bundles.kotlinxEcosystem)
    testImplementation(kotlin("test"))
    testImplementation(libs.kotest.assertions.core)
    testImplementation(libs.kotest.framework.engine)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            
            groupId = "com.hundaol"
            artifactId = "redux-core"
            version = project.version.toString()
            
            pom {
                name.set("Redux Core")
                description.set("A Redux implementation in Kotlin with Flow-based reactive state management")
                url.set("https://github.com/jmpirie/redux")
                
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                
                developers {
                    developer {
                        id.set("jmpirie")
                        name.set("John Pirie")
                    }
                }
                
                scm {
                    connection.set("scm:git:git://github.com/jmpirie/redux.git")
                    developerConnection.set("scm:git:ssh://github.com/jmpirie/redux.git")
                    url.set("https://github.com/jmpirie/redux")
                }
            }
        }
    }
    
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/jmpirie/redux")
            credentials {
                username = project.findProperty("gpr.user") as String? ?: System.getenv("USERNAME")
                password = project.findProperty("gpr.key") as String? ?: System.getenv("TOKEN")
            }
        }
    }
}