package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto.ClaimDocumentCreationRequestDto;
import ru.astondevs.mycare.dto.response.DocumentResponseDto;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;

/**
 * Маппер для сущности {@linkplain AutoClaimDocument}
 *
 * @author Mikhail Snikhovskii
 */
@Mapper(componentModel = "spring")
public interface AutoClaimDocumentMapper {

    AutoClaimDocument toEntity(ClaimDocumentCreationRequestDto dto);

    DocumentResponseDto toDto(AutoClaimDocument entity);
}
