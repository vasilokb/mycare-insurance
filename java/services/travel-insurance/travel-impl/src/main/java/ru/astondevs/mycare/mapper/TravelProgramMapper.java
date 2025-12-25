package ru.astondevs.mycare.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.astondevs.mycare.dto.TravelProgramDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.enums.Country;
import ru.astondevs.mycare.model.enums.Sport;

/**
 * Маппер для преобразования сущности {@linkplain TravelProgram}
 *
 * @author Nazar Darvesh
 */
@Mapper(componentModel = "spring")
public interface TravelProgramMapper {

    TravelProgram toTravelProgram(TravelProgramDto dto);

    TravelProgramDto toTravelProgramDto(TravelProgram travelProgram);

    @Mapping(target = "country", source = "country", qualifiedByName = "countryMapping")
    @Mapping(target = "sport", source = "sport", qualifiedByName = "sportMapping")
    TravelProgramDto toTravelProgramDto(TravelInsuranceRequest request);

    @Named("countryMapping")
    default Country mapCountry(String countryName) {
        return Country.getCountryByName(countryName);
    }
    @Named("sportMapping")
    default Sport mapSport(String sport) {
        return Sport.getSportByDescription(sport);
    }
}
