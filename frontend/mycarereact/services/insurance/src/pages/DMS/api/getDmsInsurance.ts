import { DMS_INSURANCE } from 'constants/url';
import { FormaterDateDMS } from 'pages/Travel/pages/TravelForm/components/utilits/formatedDate';
import { getCurrentProgram, getSum } from '../ApplicationFilling/components/InfoBlock/utils';
import { IFormDms } from '../types/types';
import { checkFullYear } from '../utils/checkFullYear';

export const createRequestBody = (values: IFormDms) => {
  const program = getCurrentProgram(
    values.dentalCare,
    values.emergencyHospitalization,
    values.emergencyMedicalCare
  );

  const cost = getSum(
    program,
    values.insuranceCity,
    checkFullYear(values.dateOfBirthOfInsured),
    values.paymentFrequency
  );

  return {
    individualId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    clientId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    dmsProgramId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    addressId: '3fa85f64-5717-4562-b3fc-2c963f66afa6',
    insuranceStatus: 'PENDING',
    creationDate: new Date().toISOString(),
    startDate: FormaterDateDMS(values.insuranceStartDate),
    endDate: FormaterDateDMS(values.insuranceEndDate),
    paymentFrequency: values.paymentFrequency,
    cost: Number(cost),
    paymentSum: Number(cost),
    deleted: true,
  };
};

export const getDmsInsurance = async (values: IFormDms) => {
  const body = createRequestBody(values);

  const response = await fetch(DMS_INSURANCE, {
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
