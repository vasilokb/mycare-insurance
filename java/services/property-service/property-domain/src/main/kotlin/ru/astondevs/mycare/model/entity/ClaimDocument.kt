package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.DocumentType
import java.time.LocalDateTime
import java.util.UUID

/**
 * Представляет документ, связанный со страховым требованием
 *
 * @author Vladislav Averin
 */
@Entity
class ClaimDocument (
    /**
     * Уникальный идентификатор документа
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var documentId: UUID? = null,

    /**
     * Страховое требование, с которым связан этот документ
     */
    @OneToOne
    @JoinColumn(name = "claim_id", nullable = false)
    var insuranceClaim: InsuranceClaim? = null,

    /**
     * Тип документа
     */
    @Column(nullable = false)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var documentType: DocumentType? = null,

    /**
     * Название документа
     */
    @Column(nullable = false)
    var documentName: String? = null,

    /**
     * URL документа
     */
    @Column(nullable = false)
    var documentUrl: String? = null,

    /**
     * Дата загрузки документа
     */
    @Column(nullable = false)
    var uploadDate: LocalDateTime? = null,
)

