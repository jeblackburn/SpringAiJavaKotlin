package com.jeb.agent86.getsmart

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
class GetsmartApplication

fun main(args: Array<String>) {
	runApplication<GetsmartApplication>(*args)
}
