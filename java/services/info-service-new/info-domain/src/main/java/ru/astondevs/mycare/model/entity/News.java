package ru.astondevs.mycare.model.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnTransformer;
import ru.astondevs.mycare.model.enums.NewsStatus;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class News {
    /**
     * ID новости
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID newsId;

    /**
     * Модератор
     */
    @ManyToOne
    @JoinColumn(name = "insurance_specialist_id", nullable = false)
    Moderator moderator;

    /**
     * Дата публикации новости
     */
    @Column(name = "publication_datetime", nullable = false)
    LocalDateTime publicationDateTime;

    /**
     * Новостной заголовок
     */
    @Column(nullable = false, length = 100)
    String title;

    /**
     * Основной текст новости
     */
    @Column(nullable = false)
    String text;

    /**
     * Последняя дата изменения новостного статуса
     */
    @Column(name = "update_datetime")
    LocalDateTime updateDateTime;

    /**
     * Статус новости
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @ColumnTransformer(write = "?::info_service_new.newsstatus")
    NewsStatus status;

    /**
     * Файл новости
     */
    @Column(length = 200)
    String file;
}
