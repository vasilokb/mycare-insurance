import { IBaseOption, IPaymentFrequencies } from './cargo.types';

export const LINKS = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Расчет страхования грузов', to: '' },
];

export const TYPE_PERIOD: IBaseOption[] = [
  {
    label: 'Разовая',
    value: 'ONE_TIME',
  },
  {
    label: 'Постоянная',
    value: 'MANY_TIME',
  },
];

export const PAYMENT_FREQUENCIES: IPaymentFrequencies[] = [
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

export const CARGO_TYPES: IBaseOption[] = [
  { value: 'STANDART', label: 'Cтандартный' },
  { value: 'OVERSIZED', label: 'Негабаритный' },
  { value: 'PERISHABLE', label: 'Скоропортящийся' },
  { value: 'DANGEROUS', label: 'Опасный' },
];

export const REGION_DELIVERY: IBaseOption[] = [
  { value: 'RF', label: 'РФ' },
  { value: 'EAEU', label: 'ЕАЭС' },
  { value: 'CHINA', label: 'Китай' },
];

export const TRANSPORT_TYPE: IBaseOption[] = [
  { value: 'RAILWAY', label: 'железнодорожный' },
  { value: 'AIR', label: 'воздушный' },
  { value: 'AUTOMOBILE', label: 'автомобильный' },
  { value: 'COMBINED', label: 'комбинированный' },
];

export const TITLE = 'Страхование грузов';
