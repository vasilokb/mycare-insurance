package ru.astondevs.mycare.service.chain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.OptionsDto;
import ru.astondevs.mycare.dto.TravelInsuranceDto;
import ru.astondevs.mycare.dto.TravelProgramDto;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;

/**
 * DTO для TrSr 1 - Отправка заявки на оформление туристической страховки, используется в
 * TravelInsuranceCreateChain
 *
 * @author Nazar Darvesh
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceCreateProcessDto {

    private TravelInsuranceRequest travelInsuranceRequest;

    private TravelInsuranceDto travelInsuranceDto;

    private TravelProgramDto travelProgramDto;

    private OptionsDto optionsDto;
}
