package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.TravelInsuranceRequest;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания DTO {@linkplain TravelInsuranceRequest} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class TravelInsuranceRequestUtil {

    public TravelInsuranceRequest getValidDto() {

        return TravelInsuranceRequest.builder()
            .cancellation(false)
            .accident(false)
            .personalItem(false)
            .apartment(false)
            .pregnancyComplication(false)
            .birthdate(ConstantUtil.BIRTHDAY_DATE)
            .country(ConstantUtil.INSURANCE_COUNTRY)
            .sport(ConstantUtil.INSURANCE_SPORT)
            .travelProgramType(ConstantUtil.INSURANCE_TYPE)
            .medicalCost(false)
            .medicalTransportation(false)
            .deathRepatriation(false)
            .emergStomatology(false)
            .transportCost(false)
            .urgentMessages(false)
            .lostDocuments(false)
            .legalSupport(false)
            .baggage(false)
            .thirdLiability(false)
            .observation(false)
            .individualId(ConstantUtil.INDIVIDUAL_ID)
            .insuranceStatus(ConstantUtil.INSURANCE_STATUS)
            .startDate(ConstantUtil.INSURANCE_START_DATE)
            .endDate(ConstantUtil.INSURANCE_END_DATE)
            .sumInsured(ConstantUtil.INSURANCE_SUM_INSURED)
            .cost(ConstantUtil.INSURANCE_COST)
            .instalment(ConstantUtil.INSURANCE_INSTALMENT_STRING)
            .build();
    }
}
