package ru.astondevs.mycare.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * Представляет документ, связанный со страховым требованием
 *
 * @author Pavel Zhykhar
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClaimDocument {

    /**
     * Уникальный идентификатор документа
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID documentId;

    /**
     * Страховое требование, с которым связан этот документ
     */
    @OneToOne
    @JoinColumn(name = "claim_id", nullable = false)
    private InsuranceClaim insuranceClaim;

    /**
     * Тип документа
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private DocumentType documentType;

    /**
     * Название документа
     */
    @Column(nullable = false)
    private String documentName;

    /**
     * URL документа
     */
    @Column(nullable = false)
    private String documentUrl;

    /**
     * Дата загрузки документа
     */
    @Column(nullable = false)
    private LocalDateTime uploadDate;
}

