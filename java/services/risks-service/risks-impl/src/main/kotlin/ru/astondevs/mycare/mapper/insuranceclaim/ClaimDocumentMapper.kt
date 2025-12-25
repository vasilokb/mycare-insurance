package ru.astondevs.mycare.mapper.insuranceclaim

import org.mapstruct.Mapper
import ru.astondevs.mycare.dto.claimdocument.ClaimDocumentResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest.ClaimDocumentRequest
import ru.astondevs.mycare.model.entity.ClaimDocument

/**
 * Маппер для преобразования сущностей в объекты и наоборот
 *
 * @author Aleksandr Bratchin
 */
@Mapper
interface ClaimDocumentMapper {

    /**
     * Преобразует сущность [ClaimDocument] в объект [ClaimDocumentResponse].
     *
     * @param claimDocument Сущность, представляющая документ заявки.
     * @return Объект [ClaimDocumentResponse], содержащий данные из сущности [ClaimDocument].
     */
    fun toDto(claimDocument: ClaimDocument): ClaimDocumentResponse

    /**
     * Преобразует сущность [ClaimDocumentRequest] в объект [ClaimDocument].
     *
     * @param [claimDocumentRequest] объект, содержащий данные из сущности [ClaimDocument].
     * @return Сущность [ClaimDocument].
     */
    fun toEntity(claimDocumentRequest: ClaimDocumentRequest) : ClaimDocument
}
