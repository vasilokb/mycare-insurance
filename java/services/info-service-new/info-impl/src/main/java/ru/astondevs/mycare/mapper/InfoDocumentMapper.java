package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.response.GetInfoDocumentByNameResponseDto;
import ru.astondevs.mycare.model.entity.InfoDocument;

@Mapper(componentModel = "spring")
public interface InfoDocumentMapper {

    /**
     * Преобразует {@linkplain GetInfoDocumentByNameResponseDto} в {@linkplain InfoDocument}
     */

    GetInfoDocumentByNameResponseDto toResponseDto(InfoDocument infoDocument);

}
