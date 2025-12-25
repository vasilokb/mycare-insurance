package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Контакт, ответственный за вакансию
 *
 * @author Zolin Egor
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contact {

    /**
     * Уникальный ID контакта
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID contactId;

    /**
     * Имя
     */
    @Column(nullable = false, length = 20)
    private String firstName;

    /**
     * Фамилия
     */
    @Column(nullable = false, length = 20)
    private String lastName;

    /**
     * Электронная почта
     */
    @Column(nullable = false, length = 50)
    private String email;

    /**
     * Телефон
     */
    @Column(nullable = false, length = 17)
    private String phoneNumber;

    /**
     * Телеграм
     */
    @Column(nullable = false, length = 30)
    private String telegram;
}
