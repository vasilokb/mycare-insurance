package ru.astondevs.mycare.mapper.individual;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.astondevs.mycare.dto.individual.IndividualAddressPhoneDto;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.IndividualArchive;
import ru.astondevs.mycare.service.chain.archive.IndividualChainPart;

/**
 * Маппер для преобразования {@linkplain IndividualArchive},
 * {@linkplain IndividualArchiveDto},
 * {@linkplain IndividualDto},
 * {@linkplain Individual}
 *
 * @author Egor Chagorov
 * @see IndividualChainPart
 */
@Mapper(componentModel = "spring")
public interface IndividualMapper {

    /**
     * Преобразует {@link Individual} в {@link IndividualArchive}
     *
     * @param individual объект {@link Individual}, который необходимо преобразовать
     * @return объект {@link IndividualArchive}, содержащий данные из {@link Individual}
     */
    IndividualArchive toIndividualArchive(Individual individual);

    /**
     * Обновляет поля объекта {@link Individual} на основе данных из {@link IndividualArchiveDto}
     *
     * @param archiveDto объект {@link IndividualArchiveDto}, содержащий данные для обновления
     * @param individual объект {@link Individual}, который необходимо обновить
     */
    void updateIndividualFromArchiveDto(IndividualArchiveDto archiveDto, @MappingTarget Individual individual);

    /**
     * Преобразует {@link Individual} в {@link IndividualDto}
     *
     * @param individual объект Individual который необходимо преобразовать
     * @return {@link IndividualDto}
     */
    @Mapping(source = "feedbackAllowed", target = "isFeedbackAllowed")
    IndividualDto toIndividualDto(Individual individual);

    /**
     * Преобразует IndividualDto в объект Individual.
     *
     * @param individualAddressPhoneDto DTO объект Individual, который необходимо добавить
     * @return Объект Individual, полученный из DTO объекта.
     */
    Individual mapToEntity(IndividualAddressPhoneDto individualAddressPhoneDto);

    /**
     * Преобразует {@ IndividualDto} в объект {@link Individual}.
     *
     * @param {@link IndividualDto}, который необходимо замапить
     * @return Объект {@link Individual}, полученный из DTO объекта.
     */

    @Mapping(source = "feedbackAllowed", target = "isFeedbackAllowed")
    @Mapping(target = "series", ignore = true)
    @Mapping(target = "number", ignore = true)
    @Mapping(target = "validUntil", ignore = true)
    @Mapping(target = "issuedBy", ignore = true)
    @Mapping(target = "issueDate", ignore = true)
    Individual toEntity(IndividualDto dto);
}
