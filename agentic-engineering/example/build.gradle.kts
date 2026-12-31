plugins {
    java
}

repositories { mavenCentral() }

java { toolchain { languageVersion = JavaLanguageVersion.of(21) } }

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:2.19.2")
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test { useJUnitPlatform() }

tasks.register<JavaExec>("eval") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass = "com.example.returndesk.eval.EvalMain"
}
