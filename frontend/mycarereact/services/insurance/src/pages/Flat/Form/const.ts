import { TUseObject } from '../types/TypesFlat';

export const PRICE_FLAT = [
  { value: '100000', label: 'До 100 тыс.' },
  { value: '200000', label: '100 тыс. - 200 тыс.' },
  { value: '300000', label: 'Более 200 тыс.' },
];

export const PRICE_FINISHING = [
  { value: '400000', label: 'До 500 тыс.' },
  { value: '500000', label: '500 тыс. - 1 млн.' },
  { value: '1000000', label: 'Более 1 млн.' },
];
export const RISK_FLAT_ARRAY = [
  { value: 'THEFT', label: 'Кража' },
  { value: 'ПОЖАР', label: 'Пожар' },
  { value: 'FLOODING', label: 'Затопление' },
  { value: 'NATURAL_DISASTERS', label: 'Стихийные бедствия' },
];

export const COST_POLICY_FLAT = '30 000.00';
export const COUNTRY_COMPANIES_FLAT = 'Россия';
export const INDIVIDUAL_ID_FLAT = '1f258gf87-5d6g-8h3a-d4c5-1f258gf52';

export const SESSION_STORAGE_DATA_KEY = 'flat-form-data';

//TODO исправить value, когда будет дока корректна

export const USE_OBJECT: TUseObject[] = [
  { value: 'SELF', label: 'Собственное проживание' },
  { value: 'RENT', label: 'Сдача в аренду' },
  { value: 'STRUCTURE', label: 'Личное нежилое строение' },
];
