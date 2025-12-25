import { AUTO_INSURANCE } from 'constants/url';
import { FormaterDate } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { getBackendPaymentFrequency } from 'shared/consts';
import { IFormInsurance } from '../types/types';
import { getSumCarInsurance } from '../utils/utils';

export const createRequestBody = (values: IFormInsurance) => {
  const insurancePolicyCost = 50000;
  const auto_insurance_sum = 500000;

  const paymentSum = getSumCarInsurance({
    carBirth: values.carBirth,
    carCountryRegistration: values.carCountryRegistration,
    typeInsurance: values.typeInsurance,
    autoTypes: values.autoTypes,
    paymentFrequency: Number(values.paymentFrequency),
    dateDeparture: values.dateDeparture,
    dateReturn: values.dateReturn,
  });

  const backendPaymentFrequency = getBackendPaymentFrequency(values.paymentFrequency);

  return {
    autoInsurance: {
      individualId: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf778',
      insuranceStatus: 'PENDING',
      sumInsured: auto_insurance_sum,
      cost: insurancePolicyCost,
      insuranceType: values.typeInsurance,
      startDate: FormaterDate(values.dateDeparture),
      endDate: FormaterDate(values.dateReturn),
      paymentFrequency: backendPaymentFrequency,
      paymentSum,
    },
    auto: {
      autoRegNumber: values.carNumber,
      registered: true,
      registeredCity: values.carCountryRegistration,
      pts: values.passportCar,
      vin: values.VIN,
      category: values.typeCar,
      brand: values.carMake,
      model: values.carModel,
      year: new Date(values.carBirth).getFullYear(),
      modification: values.typeBodyCar,
      power: Number(values.horsePower),
    },
    autoProgram: {
      trafficAccident: true,
      autoTheft: true,
      vandalism: true,
      fire: true,
      disaster: true,
      fallingObjects: true,
      animalCollision: true,
      responsibility: true,
    },
  };
};

export const getAutoInsurance = async (values: IFormInsurance) => {
  const body = createRequestBody(values);

  const response = await fetch(AUTO_INSURANCE, {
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
