package com.jeb.agent99

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
class Agent99Application

fun main(args: Array<String>) {
	runApplication<Agent99Application>(*args)
}
