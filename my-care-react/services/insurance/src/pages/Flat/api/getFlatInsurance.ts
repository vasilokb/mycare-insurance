import { FLAT_INSURANCE } from 'constants/url';
import { FormaterDate } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { FieldValues } from 'react-hook-form';
import { COUNTRY_COMPANIES_FLAT } from '../Form/const';
import { TFlatInsuranceRequest, TFlatInsuranceResponse } from '../types/TypesFlat';

export const getFlatInsurance = async (values: FieldValues): Promise<TFlatInsuranceResponse> => {
  const flat_insurance_sum = 1500000;
  const sum_of_payment = 15000;

  const yearOfbuilding = values.flatBirth;
  const startDate = FormaterDate(values.insuranceStartDate);
  const endDate = FormaterDate(values.insuranceEndDate);

  const body: TFlatInsuranceRequest = {
    individualId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    address: {
      country: COUNTRY_COMPANIES_FLAT,
      region: values.region,
      district: values.district,
      city: values.city,
      street: values.street,
      houseNumber: values.houseNumber,
      buildNumber: values.buildNumber,
      apartmentNumber: values.apartNumber,
    },
    apartmentParameters: {
      square: Number(values.squareFlat),
      costOfProperty: Number(values.priceFlat),
      costOfFinishing: Number(values.priceFinishing),
      yearBuildBuilding: yearOfbuilding.getFullYear(),
      risks: values.riskFlat,
    },
    propertyInsurance: {
      cost: 15000,
      startDate: '2025-02-25',
      endDate: '2025-06-20',
      sumInsured: flat_insurance_sum,
      paymentSum: sum_of_payment,
      insuranceStatus: 'PENDING',
      paymentFrequency: values.paymentFrequency,
    },
  };
  try {
    const res = await fetch(FLAT_INSURANCE, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(body),
    });
    return res.json();
  } catch (err) {
    throw new Error('FlatInsuranceError');
  }
};
