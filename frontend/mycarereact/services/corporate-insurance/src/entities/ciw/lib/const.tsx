export const SESSION_STORAGE_DATA_KEY = 'financial-risks-form-data';

export const LINKS = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Расчет страхования строительно-монтажных работ', to: '' },
];

export const TYPES_WORK = [
  { value: 'AN_OBJECT_OF_UNFINISHED_CONSTRUCTION', label: 'Объект незавершенного строительства' },
  { value: 'CONSTRUCTION_SITES', label: 'Стройплощадки' },
  { value: 'RESIDENTIAL_BUILDINGS', label: 'Жилые здания (реконструкция)' },
  { value: 'NON_RESIDENTIAL_ BUILDINGS', label: 'Не жилые здания (реконструкция)' },
];

export const TYPE_RISK = [
  {
    label: 'Базовый',
    value: 'BASIC',
  },
  {
    label: 'Полный',
    value: 'COMPREHENSIVE',
  },
  {
    label: 'Максимальный',
    value: 'MAXIMUM',
  },
];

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

export const CITIES = [
  { value: 'Москва', label: 'Москва' },
  { value: 'Санкт-Петербург', label: 'Санкт-Петербург' },
  { value: 'Нижний Новгород', label: 'Нижний Новгород' },
  { value: 'Екатеринбург', label: 'Екатеринбург' },
  { value: 'Новосибирск', label: 'Новосибирск' },
  { value: 'Ростов-на-Дону', label: 'Ростов-на-Дону' },
  { value: 'Казань', label: 'Казань' },
  { value: 'Саратов', label: 'Саратов' },
  { value: 'Самара', label: 'Самара' },
  { value: 'Челябинск', label: 'Челябинск' },
  { value: 'Красноярск', label: 'Красноярск' },
  { value: 'Хабаровск', label: 'Хабаровск' },
  { value: 'Владивосток', label: 'Владивосток' },
];

export const TYPE_BASIC_DOCUMENT = [
  { value: 'доверенность', label: 'доверенность' },
  {
    value: 'устав',
    label: 'устав',
  },
];
export const TITLE = 'Страхование строительно-монтажных работ';
