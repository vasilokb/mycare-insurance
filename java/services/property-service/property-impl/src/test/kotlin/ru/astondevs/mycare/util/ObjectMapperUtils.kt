package ru.astondevs.mycare.util

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.KotlinModule
import java.io.FileNotFoundException
import java.io.InputStream

object ObjectMapperUtils {
    private val objectMapper: ObjectMapper = ObjectMapper()
        .registerModule(KotlinModule.Builder().build())
        .registerModule(JavaTimeModule())

    @Throws(FileNotFoundException::class)
    fun <T> getObject(resourceName: String, clazz: Class<T>): T {
        return getResourceAsStream(resourceName).use { inputStream ->
            objectMapper.readValue(inputStream, clazz)
        }
    }

    private fun getResourceAsStream(resourceName: String): InputStream {
        return ObjectMapperUtils::class.java.classLoader.getResourceAsStream(resourceName)
            ?: throw FileNotFoundException("Resource file $resourceName not found.")
    }
}
