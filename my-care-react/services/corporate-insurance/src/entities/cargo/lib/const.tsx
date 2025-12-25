export const LINKS = [
  { text: 'Домашняя страница', to: '/' },
  { text: 'Расчет страхования грузов', to: '' },
];

export const TYPE_PERIOD = [
  {
    label: 'Разовая',
    value: 'Разовая',
  },
  {
    label: 'Постоянная',
    value: 'Постоянная',
  },
];

export const PAYMENT_FREQUENCIES = [
  {
    label: 'раз в месяц',
    value: '1',
  },
  {
    label: 'раз в 3 месяца',
    value: '3',
  },
  {
    label: 'раз в 6 месяцев',
    value: '6',
  },
  {
    label: 'раз в 12 месяцев',
    value: '12',
  },
];

export const CARGO_TYPES = [
  { value: 'standart', label: 'Cтандартный' },
  { value: 'oversized', label: 'Негабаритный' },
  { value: 'perishable', label: 'Скоропортящийся' },
  { value: 'dangerous', label: 'Опасный' },
];

export const REGION_DELIVERY = [
  { value: 'RF', label: 'РФ' },
  { value: 'EAEU', label: 'ЕАЭС' },
  { value: 'China', label: 'Китай' },
];

export const TRANSPORT_TYPE = [
  { value: 'railway', label: 'железнодорожный' },
  { value: 'air', label: 'воздушный' },
  { value: 'automobile', label: 'автомобильный' },
  { value: 'combined', label: 'комбинированный' },
];

export const TITLE = 'Страхование грузов';
