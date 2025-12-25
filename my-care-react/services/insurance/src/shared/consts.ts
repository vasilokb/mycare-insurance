import { insuranceRoutes } from './utils/routes/insurance';

export const BREADCRUMBS = {
  DMS: [
    { text: 'Добровольное медицинское страхование', to: insuranceRoutes.health.dms.promo },
    { text: 'Оформление', to: insuranceRoutes.health.dms.form },
  ],
  TRAVEL: [
    { text: 'Страхование путешествия', to: insuranceRoutes.travel.promo },
    { text: 'Оформление', to: insuranceRoutes.travel.form },
  ],
  CAR: [
    { text: 'Страхование авто', to: insuranceRoutes.travel.car.promo },
    { text: 'Оформление', to: insuranceRoutes.travel.car.form },
  ],
};

export const PAYMENT_FREQUENCIES: Array<{ label: string; value: string; backendValue: string }> = [
  {
    label: 'раз в месяц',
    value: '1',
    backendValue: 'ONCE_IN_MONTH',
  },
  {
    label: 'раз в 3 месяца',
    value: '3',
    backendValue: 'ONCE_IN_THREE_MONTHS',
  },
  {
    label: 'раз в 6 месяцев',
    value: '6',
    backendValue: 'ONCE_IN_SIX_MONTHS',
  },
  {
    label: 'Целиком',
    value: '12',
    backendValue: 'ONCE_IN_TWELVE_MONTHS',
  },
];

export const getBackendPaymentFrequency = (value: string): string => {
  const frequency = PAYMENT_FREQUENCIES.find((item) => item.value === value);
  return frequency ? frequency.backendValue : '';
};
