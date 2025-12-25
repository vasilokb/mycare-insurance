package ru.astondevs.mycare

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.client.discovery.EnableDiscoveryClient

@SpringBootApplication
@EnableDiscoveryClient
class RisksImplApplication

fun main(args: Array<String>) {
    runApplication<RisksImplApplication>(*args)
}
