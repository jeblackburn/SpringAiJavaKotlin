plugins {
	kotlin("jvm") version "2.3.10"
	kotlin("plugin.spring") version "2.3.10"
	id("org.springframework.boot") version "3.5.13"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.jeb.agent86"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

extra["springAiVersion"] = "1.1.4"

dependencies {
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("io.github.oshai:kotlin-logging-jvm:7.0.0")
	implementation("org.springframework.ai:spring-ai-starter-model-ollama")
	implementation("org.springframework.ai:spring-ai-starter-model-openai")
	implementation("org.springaicommunity:spring-ai-agent-utils:0.7.0")
	implementation(files("/Users/jon.blackburn/workspace/personal/spring-ai-agent-utils/spring-ai-agent-utils/target/spring-ai-agent-utils-0.8.0-SNAPSHOT.jar"))
	implementation("dev.langchain4j:langchain4j-open-ai-spring-boot-starter:1.13.0-beta23")
	implementation("dev.langchain4j:langchain4j-ollama-spring-boot-starter:1.13.0-beta23")
	implementation("dev.langchain4j:langchain4j-spring-boot-starter:1.13.0-beta23")
	implementation("dev.langchain4j:langchain4j-kotlin:1.13.0-beta23")
	runtimeOnly("com.fasterxml.jackson.module:jackson-module-kotlin:3.1.2")
//	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
	}
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}
