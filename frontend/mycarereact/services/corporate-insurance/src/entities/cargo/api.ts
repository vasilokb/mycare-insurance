import { getBackendPaymentFrequency } from 'entities/ciw/lib/const';
import { CARGO_SERVICE_URL } from 'shared/constants/url';
import { formatDate } from 'shared/utils/Date/formatDate';
import { getPrice } from './lib/helpers/getPrice';
import { IFormCargoInsurance, IRequestCargoBody } from './lib/types';

export const createRequestBody = (values: IFormCargoInsurance): IRequestCargoBody => {
  const backendPaymentFrequency = getBackendPaymentFrequency(values.paymentFrequency);

  const cargoPrice = getPrice(values.cargoCost, {
    cargoType: values.cargoType,
    regionDelivery: values.regionDelivery,
    transportType: values.transportType,
    paymentFrequency: Number(values.paymentFrequency),
  });

  return {
    riskInsurance: {
      companyId: '779137e5-dd9a-4353-8d68-391559ad92ee',
      cost: Number(cargoPrice),
      startDate: formatDate(values.insurancePeriod.insuranceStartDate),
      endDate: formatDate(values.insurancePeriod.insuranceEndDate),
      paymentFrequency: backendPaymentFrequency,
      paymentSum: Number(cargoPrice),
      sumInsured: Number(cargoPrice),
    },
    cargoInsurance: {
      cargoType: values.cargoType,
      deliveryRegion: values.regionDelivery,
      cargoCost: Number(values.cargoCost),
      transportType: values.transportType,
      cargoPeriod: values.typePeriod,
    },
  };
};

export const getCargoInsurance = async (body: IRequestCargoBody): Promise<IRequestCargoBody> => {
  const response = await fetch(CARGO_SERVICE_URL, {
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

  return response.json() as Promise<IRequestCargoBody>;
};
