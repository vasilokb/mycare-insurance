package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.TravelClaimDocumentDto;
import ru.astondevs.mycare.dto.request.TravelClaimDocumentRequest;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;

/**
 * Маппер для преобразования сущности {@linkplain TravelClaimDocument}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring")
public interface TravelClaimDocumentMapper {

    TravelClaimDocument toTravelClaimDocument(TravelClaimDocumentDto dto);

    TravelClaimDocumentDto toTravelClaimDocumentDto(TravelClaimDocument travelClaim);

    List<TravelClaimDocument> toEntityList(List<TravelClaimDocumentRequest> listDto);

    List<TravelClaimDocumentDto> toDtoList(List<TravelClaimDocument> documents);

}
