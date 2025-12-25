import { PROPERTY_INSURANCE } from 'constants/url';
import { FormaterDate } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { IFormHouseInsurance } from '../types/types';
import { getPriceHouseInsurance } from '../utils/getPriseHouseInsurance';

export const createRequestBody = (values: IFormHouseInsurance) => {
  const userId = 'c96b8b84-09b5-4ab4-9632-b6fca3f6cba5';
  const insurancePolicyCost = 5000000.56;
  const dms_insurance_sum = 5000000.56;

  const paymentSum = getPriceHouseInsurance({
    dateOfBirth: values.date0fBirth,
    cityFlat: values.cityFlat,
    walls: values.houseProperty.walls,
    location: values.houseProperty.location,
    oldBuilding: values.oldBuilding,
    program: values.houseProperty.program,
    paymentFrequency: values.paymentFrequency,
  });

  return {
    individualId: userId,
    address: {
      country: values.address.country,
      region: values.address.region,
      district: values.address.district,
      city: values.address.city,
      street: values.address.street,
      houseNumber: values.address.houseNumber,
      buildNumber: values.address.buildNumber,
    },
    houseProperty: {
      cost: insurancePolicyCost,
      startDate: FormaterDate(values.propertyInsurance.insuranceStartDate),
      endDate: FormaterDate(values.propertyInsurance.insuranceEndDate),
      sumInsured: dms_insurance_sum,
      paymentSum: paymentSum,
    },
    propertyInsurance: {
      houseType: values.houseProperty.walls,
      yearBuildHouse: values.houseProperty.flatBirth,
      geography: values.houseProperty.location,
      program: values.houseProperty.program,
    },
  };
};

export const getHouseInsurance = async (values: IFormHouseInsurance) => {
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
