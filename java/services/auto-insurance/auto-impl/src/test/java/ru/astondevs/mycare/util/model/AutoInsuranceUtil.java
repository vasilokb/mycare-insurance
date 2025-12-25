package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoInsuranceUtil {

    public AutoInsurance getAutoInsurance() {
        return AutoInsurance.builder()
            .autoInsuranceId(ConstantUtil.INSURANCE_ID)
            .individualId(ConstantUtil.INDIVIDUAL_ID)
            .autoProgram(AutoProgramUtil.getValid())
            .creationDate(ConstantUtil.INSURANCE_CREATION_DATE)
            .isDeleted(false)
            .insuranceStatus(ConstantUtil.INSURANCE_STATUS)
            .sumInsured(ConstantUtil.INSURANCE_SUM_INSURED)
            .cost(ConstantUtil.INSURANCE_COST)
            .insuranceType(ConstantUtil.INSURANCE_TYPE)
            .auto(AutoUtil.getValid())
            .startDate(ConstantUtil.INSURANCE_START_DATE)
            .endDate(ConstantUtil.INSURANCE_END_DATE)
            .paymentFrequency(ConstantUtil.INSURANCE_PAYMENT_FREQUENCY)
            .paymentSum(ConstantUtil.INSURANCE_PAYMENT_SUM)
            .build();
    }

    public AutoInsurance getRenewalAfterSaving() {
        AutoInsurance insurance = getRenewalBeforeSaving();

        insurance.setAutoInsuranceId(ConstantUtil.INSURANCE_ID_RENEWAL);
        insurance.setCreationDate(ConstantUtil.INSURANCE_CREATION_DATE_RENEWAL);

        return insurance;
    }

    public AutoInsurance getRenewalBeforeSaving() {
        AutoInsurance insurance = getAutoInsurance();

        insurance.setAutoInsuranceId(null);
        insurance.setCreationDate(null);
        insurance.setCost(ConstantUtil.INSURANCE_COST_RENEWAL);
        insurance.setStartDate(ConstantUtil.INSURANCE_START_DATE_RENEWAL);
        insurance.setEndDate(ConstantUtil.INSURANCE_END_DATE_RENEWAL);
        insurance.setPaymentFrequency(ConstantUtil.INSURANCE_PAYMENT_FREQUENCY_RENEWAL);
        insurance.setPaymentSum(ConstantUtil.INSURANCE_PAYMENT_SUM_RENEWAL);

        return insurance;
    }

    public AutoInsurance getAutoInsuranceWithoutIndividualId() {
        return AutoInsurance.builder()
                .autoInsuranceId(ConstantUtil.INSURANCE_ID)
                .autoProgram(AutoProgramUtil.getValid())
                .creationDate(ConstantUtil.INSURANCE_CREATION_DATE)
                .isDeleted(false)
                .insuranceStatus(ConstantUtil.INSURANCE_STATUS)
                .sumInsured(ConstantUtil.INSURANCE_SUM_INSURED)
                .cost(ConstantUtil.INSURANCE_COST)
                .insuranceType(ConstantUtil.INSURANCE_TYPE)
                .auto(AutoUtil.getValid())
                .startDate(ConstantUtil.INSURANCE_START_DATE)
                .endDate(ConstantUtil.INSURANCE_END_DATE)
                .paymentFrequency(ConstantUtil.INSURANCE_PAYMENT_FREQUENCY)
                .paymentSum(ConstantUtil.INSURANCE_PAYMENT_SUM)
                .build();
    }
}
