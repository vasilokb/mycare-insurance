import { COMMERCIAL_SERVICE_URL } from 'shared/constants/url';
import { formatDate } from 'shared/utils/Date/formatDate';
import { getCommercialPrice } from './lib/utils/getCommercialPrice';
import { IFormInsurance, IRequestBody } from './lib/types';

export const createRequestBody = (values: IFormInsurance): IRequestBody => {
  const commercialPrice = getCommercialPrice({
    typeRiskFire: values.typeRisk.fire,
    typeRiskWater: values.typeRisk.water,
    city: values.insuranceCity,
    typeOffice: values.typeOffice,
    insuranceSumMoveable: values.moveAbleTransport.insuranceSumMoveable,
    insuranceSquare: values.insuranceSquare,
    paymentFrequency: values.paymentFrequency,
  });

  return {
    commercial_type: values.typeOffice,
    square: values.insuranceSquare,
    is_chattel: values.moveAbleTransport.moveAble,
    cost_chattel: values.moveAbleTransport.insuranceSumMoveable,
    addressId: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf728',
    cost: Number(commercialPrice),
    is_deleted: false,
    start_date: formatDate(values.insurancePeriod.insuranceStartDate),
    end_date: formatDate(values.insurancePeriod.insuranceEndDate),
    insurance_status: 'PENDING',
    sum_insured: 250000000,
    payment_frequency: values.paymentFrequency,
    payment_sum: 1500000,
    company_id: '1b2e8fef-06f7-4dc4-848b-b36dc5ebf730',
    property_type_id: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf741',
    property_id: '1b2e8fef-06f7-4dc4-848b-b26dc5ebf733',
  };
};

export const getCommercialInsurance = async (values: IFormInsurance): Promise<IRequestBody> => {
  const body = createRequestBody(values);

  const response = await fetch(COMMERCIAL_SERVICE_URL, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(body),
  });

  if (response.ok) {
    return (await response.json()) as IRequestBody;
  } else {
    const error = await response.json();
    throw new Error(error.message || 'Request failed');
  }
};
