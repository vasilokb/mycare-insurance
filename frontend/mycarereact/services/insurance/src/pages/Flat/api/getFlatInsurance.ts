import { FLAT_INSURANCE } from 'constants/url';
import { FieldValues } from 'react-hook-form';
import { COUNTRY_COMPANIES_FLAT } from '../Form/const';
import { TFlatInsuranceRequest, TFlatInsuranceResponse } from '../types/TypesFlat';

export const getFlatInsurance = async (values: FieldValues): Promise<TFlatInsuranceResponse> => {
  const flat_insurance_sum = 1500000;
  const sum_of_payment = 15000;

  const dateObj = new Date(values.flatBirth);
  const year = dateObj.getFullYear();

  ///TODO исправить дефолтные поля, когда будет дока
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
      yearBuild: year,
      usage: values.usageFlat,
      thirdLiability: values.thirdLiability,
      wallMaterial: 'MIXED',
      propertyType: 'HOUSE_PROPERTY',
    },
    propertyInsurance: {
      cost: 30000,
      startDate: '0035-09-15',
      endDate: '0025-12-15',
      sumInsured: flat_insurance_sum,
      paymentSum: sum_of_payment,
      insuranceStatus: 'PENDING',
      paymentFrequency: 'ONCE_IN_MONTH',
      risksTheft: true,
      risksFire: false,
      risksFlooding: false,
      risksDisasters: true,
      documents: 'https://example.com/document.jpg',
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
