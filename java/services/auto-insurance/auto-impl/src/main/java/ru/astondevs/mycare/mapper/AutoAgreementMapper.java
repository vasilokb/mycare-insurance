package ru.astondevs.mycare.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * Маппер для сущности {@linkplain AutoAgreement} в DTO {@link AutoAgreementInfoResponseDto}.
 *
 * @author Evgeniy Rusakov
 */
@Mapper(componentModel = "spring", imports = {PaymentStatus.class})
public interface AutoAgreementMapper {

    /**
     * Преобразует сущность AutoAgreement в DTO AutoAgreementInfoResponseDto.
     *
     * @param autoAgreement сущность договора автострахования
     * @return DTO с информацией о договоре
     */
    @Mapping(source = "autoInsurance", target = "autoInsuranceDto")
    AutoAgreementInfoResponseDto toDto(AutoAgreement autoAgreement);

    /**
     * Преобразует список сущностей AutoAgreement в список DTO.
     *
     * @param autoAgreements список сущностей договоров автострахования
     * @return список DTO с информацией о договорах
     */
    List<AutoAgreementInfoResponseDto> toDtoList(List<AutoAgreement> autoAgreements);
}
