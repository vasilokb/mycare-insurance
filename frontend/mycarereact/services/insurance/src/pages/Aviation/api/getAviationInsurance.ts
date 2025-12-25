import { AVIATION_INSURANCE } from 'constants/url';
import { FormaterDate } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { FieldValues } from 'react-hook-form';
import { TAviationInsuranceRequest, TAviationInsuranceResponse } from '../types/TypesAviation';

export const getAviationInsurance = async (
  values: FieldValues
): Promise<TAviationInsuranceResponse> => {
  try {
    const startDate = FormaterDate(values.policyDate.startDate);
    const endDate = FormaterDate(values.policyDate.endDate);
    const certificateValidity = FormaterDate(values.policyDate.certificateValidity);

    const body: TAviationInsuranceRequest = {
      travelInsurance: {
        individualId: '10111681-d18f-4830-ac25-c1f3460d6311',
        insuranceStatus: 'PENDING',
        startDate: startDate,
        endDate: endDate,
        sumInsured: Number(values.sumInsured),
        cost: 2000,
        instalment: values.paymentFrequency,
      },
      aviationProgram: {
        aircraftType: values.aircraftType,
        flightPurpose: values.flightPurpose[0],
        amountCivilLiability: Number(values.sumInsured),
        pilotQualification: values.pilotQualification,
      },
      aircraft: {
        operatorName: values.operatorName,
        registrationNumber: values.registrationNumber,
        certificateNumber: values.certificateNumber,
        certificateValidity: certificateValidity,
      },
      peopleOnBoard: {
        crewCount: values.crewCount,
        amountOneCrew: Number(values.amountOneCrew),
        passengersCount: values.passengersCount,
        amountOnePass: Number(values.amountOnePass),
        personalItems: values.personalItems,
        medicalExpenses: values.medicine,
      },
    };
    const res = await fetch(AVIATION_INSURANCE, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(body),
    });
    return res.json();
  } catch (err) {
    throw new Error('AviationInsuranceError');
  }
};
