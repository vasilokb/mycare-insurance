package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.document.response.DetailedCompanyInfoDocumentDto;
import ru.astondevs.mycare.dto.document.response.DocumentResponseDto;
import ru.astondevs.mycare.model.entity.Document;
import ru.astondevs.mycare.model.projection.DocumentProjection;

/**
 * Маппер для преобразования сущностей и DTO, связанных с документами.
 * <p>
 * Этот интерфейс использует MapStruct для автоматического маппинга полей между сущностями
 * {@link Document}, DTO и проекциями {@link DocumentProjection}. Основное назначение —
 * преобразование данных для операций с документами в API.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface DocumentMapper {

    /**
     * Преобразует DTO ответа документа в сущность Document.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param dto DTO ответа документа {@link DocumentResponseDto}
     * @return сущность документа {@link Document}
     */
    Document toEntity(DocumentResponseDto dto);

    /**
     * Преобразует сущность Document в DTO ответа.
     * <p>
     * Маппинг выполняется автоматически на основе имен полей.
     *
     * @param entity сущность документа {@link Document}
     * @return DTO ответа документа {@link DocumentResponseDto}
     */
    DocumentResponseDto toDto(Document entity);

    /**
     * Преобразует проекцию DocumentProjection в DTO DetailedCompanyInfoDocumentDto.
     * <p>
     * Маппинг включает:
     * <ul>
     *     <li>documentId — из id</li>
     *     <li>expirationDate — из expiredAt</li>
     * </ul>
     * Именованный метод для специфического использования.
     *
     * @param documentProjection проекция документа {@link DocumentProjection}
     * @return DTO детальной информации о документе компании {@link DetailedCompanyInfoDocumentDto}
     */
    @Mapping(target = "documentId", source = "id")
    @Mapping(target = "expirationDate", source = "expiredAt")
    @Named("toDetailedCompanyDocumentInfoDto")
    DetailedCompanyInfoDocumentDto toDetailedCompanyDocumentInfoDto(
        DocumentProjection documentProjection);
}