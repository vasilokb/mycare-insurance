import { CIW_SERVICE_URL } from 'shared/constants/url';
import { formatDate } from 'shared/utils/Date/formatDate';
import { getBackendPaymentFrequency } from './lib/const';
import { IFormCiwInsurance, IRequestCiwBody } from './lib/types';
import { getSum } from './lib/utils';

export const createRequestBody = (values: IFormCiwInsurance): IRequestCiwBody => {
  const ciwPrice = getSum(
    values.typeRisk,
    values.insuranceCity,
    values.insuranceSquare,
    values.insuranceSum,
    Number(values.paymentFrequency)
  );

  const backendPaymentFrequency = getBackendPaymentFrequency(values.paymentFrequency);

  return {
    riskInsurance: {
      companyId: '779137e5-dd9a-4353-8d68-391559ad92ee',
      cost: Number(ciwPrice),
      startDate: formatDate(values.insurancePeriod.insuranceStartDate),
      endDate: formatDate(values.insurancePeriod.insuranceEndDate),
      paymentFrequency: backendPaymentFrequency,
      paymentSum: Number(ciwPrice),
      sumInsured: Number(ciwPrice),
    },
    constructionInstallation: {
      constructionType: values.insuranceType,
      constructionRegion: values.insuranceCity,
      constructionCost: Number(values.insuranceSum),
      constructionRiskType: values.typeRisk,
      constructionSquare: Number(values.insuranceSquare),
    },
  };
};

export const getCiwInsurance = async (body: IRequestCiwBody): Promise<IRequestCiwBody> => {
  const response = await fetch(CIW_SERVICE_URL, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(body),
  });

  if (!response.ok) {
    const error = await response.json();
    throw new Error(error.message || 'Request failed');
  }

  return response.json() as Promise<IRequestCiwBody>;
};
