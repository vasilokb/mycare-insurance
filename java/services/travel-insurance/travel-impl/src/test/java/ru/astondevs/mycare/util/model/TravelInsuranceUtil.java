package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания entity {@linkplain TravelInsurance} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class TravelInsuranceUtil {

    public TravelInsurance getValid() {

        TravelInsurance travelInsurance = new TravelInsurance();
        travelInsurance.setTravelInsuranceId(ConstantUtil.INSURANCE_ID);
        travelInsurance.setIndividualId(ConstantUtil.INDIVIDUAL_ID);
        travelInsurance.setCreationDate(ConstantUtil.INSURANCE_CREATION_DATE);
        travelInsurance.setRejectionReport(ConstantUtil.INSURANCE_REJECTION_REPORT);
        travelInsurance.setStartDate(ConstantUtil.INSURANCE_START_DATE);
        travelInsurance.setEndDate(ConstantUtil.INSURANCE_END_DATE);
        travelInsurance.setIsDeleted(false);
        travelInsurance.setSumInsured(ConstantUtil.INSURANCE_SUM_INSURED);
        travelInsurance.setTravelProgram(new TravelProgram());
        travelInsurance.setCost(ConstantUtil.INSURANCE_COST);
        travelInsurance.setInstalment(ConstantUtil.INSTALMENT);
        travelInsurance.setAviationProgram(new AviationProgram());

        return travelInsurance;
    }
}
