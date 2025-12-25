import { AUTO_PAYMENT_URL } from 'shared/constants/url';
import { formatDate } from 'shared/utils/date/dateUtils';
import { IFormAutoValues, IFormPaymentAuto } from '../types/types';

export const createRequestBody = (values: IFormAutoValues) => {
  return {
    autoAgreementId: '0528d3ce-67cb-414d-8246-3e57636a1408',
    claimAmount: Number(values.claimAmount),
    descriptionOfDamage: values.descriptionOfDamage,
    dataOfAccident: formatDate(values.dateOfAccident),
    documents: [
      {
        documentType: values.documentType,
        documentName: values.documentName,
        documentUrl: 'https://example.com/documents/' + encodeURIComponent(values.documentName),
      },
    ],
  };
};

export const createAutoPayment = async (body: IFormPaymentAuto): Promise<IFormPaymentAuto> => {
  const response = await fetch(AUTO_PAYMENT_URL, {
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

  return response.json();
};
