package ru.astondevs.mycare.mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.ClaimDocumentDto;
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;

/**
 * Маппер для преобразования {@linkplain ClaimDocumentDto} и {@linkplain ClaimDocument}
 *
 * @author Pavel Zhykhar
 */
@Mapper(componentModel = "spring")
public interface ClaimDocumentMapper {

    /**
     * Преобразует DTO документа заявки в сущность с установкой даты загрузки
     *
     * @param claimDocumentDto DTO документа заявки
     * @return объект сущности {@link ClaimDocument}
     */
    @Mapping(target = "uploadDate", expression = "java(getCurrentDateTime())")
    ClaimDocument mapToEntity(ClaimDocumentDto claimDocumentDto);


    /**
     * Преобразует сущность документа заявки в DTO
     *
     * @param claimDocument сущность документа заявки
     * @return объект {@link ClaimDocumentDto}
     */
    ClaimDocumentDto mapToDto(ClaimDocument claimDocument);

    /**
     * Преобразует сущность документа заявки в ответ документа
     *
     * @param claimDocument сущность документа заявки
     * @return объект {@link DocumentResponse}
     */
    DocumentResponse mapToDocument(ClaimDocument claimDocument);

    /**
     * Преобразует ответ документа в сущность документа заявки
     *
     * @param documentResponse ответ документа
     * @return объект сущности {@link ClaimDocument}
     */
    ClaimDocument mapToDocumentClaim(DocumentResponse documentResponse);

    default List<ClaimDocument> toEntity(List<ClaimDocumentRequest> claimDocumentRequestList,
        UUID claimId) {
        List<ClaimDocument> claimDocuments = toEntity(claimDocumentRequestList);

        for (ClaimDocument claimDocument : claimDocuments) {
            claimDocument.setInsuranceClaim(new InsuranceClaim());
            claimDocument.getInsuranceClaim().setClaimId(claimId);
            claimDocument.setUploadDate(LocalDateTime.now());
        }

        return claimDocuments;
    }

    List<ClaimDocument> toEntity(List<ClaimDocumentRequest> claimDocumentRequestList);

    default LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
}
