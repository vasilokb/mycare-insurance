package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.document.response.DocumentResponseDto;
import ru.astondevs.mycare.model.entity.Document;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    Document toEntity(DocumentResponseDto dto);

    DocumentResponseDto toDto(Document entity);
}