plugins {
	kotlin("jvm") version "2.2.21"
	kotlin("plugin.spring") version "2.2.21"
	id("org.springframework.boot") version "4.0.5"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.jeb"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(24)
	}
}

repositories {
	mavenCentral()
}

extra["springAiVersion"] = "2.0.0-M4"

dependencies {
//	implementation("org.springframework.boot:spring-boot-starter-data-mongodb-reactive")
//	implementation("org.springframework.boot:spring-boot-starter-webclient")
//	implementation("org.springframework.boot:spring-boot-starter-webflux")
//	implementation("org.springframework.boot:spring-boot-starter-webmvc")
//	implementation("io.projectreactor.kotlin:reactor-kotlin-extensions")
//	implementation("org.jetbrains.kotlin:kotlin-reflect")
//	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")
//	implementation("org.springframework.ai:spring-ai-advisors-vector-store")
//	implementation("org.springframework.ai:spring-ai-starter-mcp-server-webflux")
//	implementation(platform("org.springframework.ai:spring-ai-bom:2.0.0-M4"))
//	implementation("org.springframework.boot:spring-boot-starter:4.0.5")
	implementation("org.springframework.ai:spring-ai-starter-model-openai")
//	implementation("org.springframework.ai:spring-ai-starter-vector-store-mongodb-atlas")
	implementation("org.springaicommunity:spring-ai-agent-utils:0.7.0")
	implementation("tools.jackson.module:jackson-module-kotlin")
	implementation("org.springframework.ai:spring-ai-starter-model-ollama")
	implementation("io.github.oshai:kotlin-logging-jvm:7.0.3")
//	testImplementation("org.springframework.boot:spring-boot-starter-data-mongodb-reactive-test")
//	testImplementation("org.springframework.boot:spring-boot-starter-webclient-test")
//	testImplementation("org.springframework.boot:spring-boot-starter-webflux-test")
//	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
//	testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test")
	testImplementation("org.junit.jupiter:junit-jupiter-api:6.0.3")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
	}
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}
