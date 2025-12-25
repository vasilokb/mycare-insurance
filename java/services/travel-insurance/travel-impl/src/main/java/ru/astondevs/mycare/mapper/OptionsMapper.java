package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import ru.astondevs.mycare.dto.OptionsDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.model.entity.Options;

/**
 * Маппер для преобразования сущности {@linkplain Options}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring")
public interface OptionsMapper {

    Options toOptions(OptionsDto dto);

    OptionsDto toOptionsDto(Options options);

    Options toOptions(TravelInsuranceRequest travelInsuranceRequest);
}
