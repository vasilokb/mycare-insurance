package ru.astondevs.mycare.util

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object DateUtils {
    @JvmStatic
    fun parseDate(date: String): LocalDate {
        return LocalDate.parse(date, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
    }
    @JvmStatic
    fun parseDateTime(date: String): LocalDateTime {
        return LocalDateTime.parse(date, DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss.SSS"))
    }
}