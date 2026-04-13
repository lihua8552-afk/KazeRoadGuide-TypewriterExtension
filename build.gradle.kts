plugins {
    kotlin("jvm") version "2.2.10"
    id("io.github.goooler.shadow") version "8.1.8"
}

group = "com.kazemar"
version = "1.0.0"

repositories {
    maven("https://maven.aliyun.com/repository/public")
    mavenCentral()
}

dependencies {
    compileOnly(kotlin("stdlib"))
    // libs/ 目录下放入:
    //   Typewriter-x.x.x.jar  (Typewriter 插件本体, 包含 core + engine-paper)
    //   KazeRoadGuide-1.0.0.jar (KazeRoadGuide 插件)
    //   paper-api-1.21.11-R0.1-SNAPSHOT.jar (Paper API)
    compileOnly(fileTree("libs") { include("*.jar") })
    // Paper 服务端解压后的 libraries 目录, 提供 Adventure 等传递依赖
    compileOnly(fileTree(file("../../1.21.11原创RPG服务端/libraries")) { include("**/*.jar") })
}

val targetJavaVersion = 21

java {
    val javaVersion = JavaVersion.toVersion(targetJavaVersion)
    sourceCompatibility = javaVersion
    targetCompatibility = javaVersion
    toolchain.languageVersion.set(JavaLanguageVersion.of(targetJavaVersion))
}

kotlin {
    jvmToolchain(targetJavaVersion)
}

tasks.shadowJar {
    archiveBaseName.set("KazeRoadGuideExtension")
    archiveClassifier.set("")
    // 排除 Kotlin 标准库和 Jetbrains 注解 (运行时由 Typewriter 提供)
    exclude("kotlin/**")
    exclude("org/intellij/**")
    exclude("org/jetbrains/**")
    exclude("META-INF/maven/**")
    minimize()
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
