package ru.astondevs.mycare.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime
import java.util.UUID
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import ru.astondevs.mycare.model.enums.DocumentType

/**
 * Документ, связанный с заявлением на страховую выплату
 *
 * @author Aleksandr Bratchin
 */
@Entity
@Table(name = "claim_document")
class ClaimDocument(

    /**
     * Id документа
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var documentId: UUID,

    /**
     * Заявление на страховую выплату, к которому прикреплен документ
     */
    @ManyToOne
    @JoinColumn(name = "claim_id", nullable = false)
    var claim: RiskInsuranceClaim,

    /**
     * Тип документа (Фотография, Акт осмотра и т.д.)
     */
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "document_type", nullable = false)
    var documentType: DocumentType,

    /**
     * Название документа
     */
    @Column(name = "document_name", length = 255, nullable = false)
    var documentName: String,

    /**
     * URL документа0
     */
    @Column(name = "document_url", length = 255, nullable = false)
    var documentUrl: String,

    /**
     * Дата и время загрузки документа
     */
    @CreationTimestamp
    @Column(name = "upload_date", nullable = false,
        updatable = false, insertable = false)
    var uploadDate: LocalDateTime?
)
