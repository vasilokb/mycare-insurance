package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.astondevs.mycare.dto.request.AutoInsuranceToCreateDto;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.entity.AutoProgram;

import java.util.List;

/**
 * Маппер для сущности {@linkplain AutoInsurance}
 *
 * @author Victor Vityushov
 */
@Mapper(componentModel = "spring")
public interface AutoInsuranceMapper {

    /**
     * Преобразует {@link AutoInsuranceToCreateDto ,Auto,AutoProgram } в {@link AutoInsurance}
     *
     * @param auto                 объект, который нужно преобразовать
     * @param autoProgram          объект, который нужно преобразовать
     * @param autoInsuranceToCreateDto объект, который нужно преобразовать
     * @return AutoInsurance
     */
    @Mapping(target = "isDeleted", constant = "false")
    @Mapping(target = "creationDate", expression = "java(java.time.LocalDateTime.now())")
    AutoInsurance mapToEntity(Auto auto, AutoProgram autoProgram,
        AutoInsuranceToCreateDto autoInsuranceToCreateDto);

    /**
     * Преобразует {@linkplain AutoInsurance} в {@linkplain InsuranceByIndividualIdResponseDto}
     * с вложенными сущностями {@linkplain AutoProgram}, {@linkplain AutoProgram}
     *
     * @param insurance который и содержит все влоенные поля
     * @return Dto для ответа на запрос
     */
    List<InsuranceByIndividualIdResponseDto> toIndividualIdResponse(List<AutoInsurance> insurance);
}
