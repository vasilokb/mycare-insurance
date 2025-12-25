package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.FaqTagType;

import java.util.UUID;

/**
 * Блок Вопросы и ответы (FAQ)
 *
 * @author Zolin Egor
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faq {
    /**
     * Уникальный ID faq
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID faqId;

    /**
     * Тема faq
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private FaqTagType tag;

    /**
     * Порядковый номер faq
     */
    @Column(nullable = false)
    private Integer faqNumber;

    /**
     * Вопрос
     */
    @Column(nullable = false, length = 100)
    private String question;

    /**
     * Ответ
     */
    @Column(nullable = false, length = 200)
    private String answer;
}