package ru.astondevs.mycare.model.entity

import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import ru.astondevs.mycare.model.enums.Status
import java.util.Date


@jakarta.persistence.Entity
class Outbox {
    /**
     * id записи
     */
    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: java.util.UUID? = null

    /**
     * Сообщение для отправки
     */
    @jakarta.persistence.Column(name = "load_message", columnDefinition = "json", nullable = false)
    var loadMessage: String? = null

    /**
     * Статус заявки/полиса страхования
     */
    @jakarta.persistence.Column(nullable = false)
    var insuranceStatus: ru.astondevs.mycare.model.enums.InsuranceStatus? = null

    /**
     * Дата и время создания сообщения
     */
    @jakarta.persistence.Column(nullable = false)
    var creationDate: Date? = null

    /**
     * Статус отправки сообщения
     */
    @jakarta.persistence.Column(nullable = false)
    var status: Status? = null
}
