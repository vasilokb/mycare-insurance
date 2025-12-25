import { PROPERTY_INSURANCE } from 'constants/url';
import { FormaterDateDMS } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { getBackendPaymentFrequency } from 'shared/consts';
import { IFormAutoInsurance } from '../types/types';
import { getYearFromISOString } from '../utils/getAgeFromFlatBirth';

export const createRequestBody = (values: IFormAutoInsurance) => {
  const userId = '3fa85f64-5717-4562-b3fc-2c963f66afa6';
  const insurancePolicyCost = 5000000.56;

  const backendPaymentFrequency = getBackendPaymentFrequency(values.paymentFrequency);

  // const paymentSum = getPriceHouseInsurance({
  //   dateOfBirth: values.date0fBirth,
  //   cityFlat: values.cityFlat,
  //   walls: values.apartmentParameters.wallMaterial,
  //   location: values.houseProperty.location,
  //   oldBuilding: values.oldBuilding,
  //   program: values.houseProperty.program,
  //   paymentFrequency: values.paymentFrequency,
  // });

  return {
    individualId: userId,
    address: {
      country: values.country,
      region: values.region,
      district: values.district,
      city: values.city,
      street: values.street,
      houseNumber: values.houseNumber,
      buildNumber: values.buildNumber,
      apartmentNumber: '28',
    },
    apartmentParameters: {
      square: 55,
      costOfProperty: 200000,
      costOfFinishing: 300000,
      yearBuild: getYearFromISOString(String(values.flatBirth)),
      usage: 'SELF',
      thirdLiability: false,
      wallMaterial: values.walls,
      propertyType: 'HOUSE_PROPERTY',
    },
    propertyInsurance: {
      cost: 30000,
      startDate: FormaterDateDMS(values.insuranceStartDate),
      endDate: FormaterDateDMS(values.insuranceEndDate),
      sumInsured: insurancePolicyCost,
      paymentSum: 15000,
      insuranceStatus: 'PENDING',
      paymentFrequency: backendPaymentFrequency,
      risksTheft: true,
      risksFire: false,
      risksFlooding: false,
      risksDisasters: true,
      documents: 'https://example.com/document.jpg',
    },
  };
};

export const getHouseInsurance = async (values: IFormAutoInsurance) => {
  const body = createRequestBody(values);

  const response = await fetch(PROPERTY_INSURANCE, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(body),
  });

  if (response.ok) {
    return await response.json();
  } else {
    const error = await response.json();
    throw new Error(error.message || 'Request failed');
  }
};
