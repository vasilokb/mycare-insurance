export const AIRCRAFT_TYPE = [
  { item: 'Сверхлегкое воздушное судноМаксисальный взелтный вес менее 495 кг', id: 1 },
  {
    item: 'Легкое воздушное судно Максимальный вес самолета 5700 кг, вертолета - до 3100кг',
    id: 2,
  },
  {
    item: 'Другое воздушное судно Максимальный взлетный вес самолета более 5700 кгб вертолета - более 3100 кг.',
    id: 3,
  },
];

export const LIABILITY_INSURANCE = [
  { item: 'Авиация общего назначения', id: 1, name: 'flightPurpose' },
  { item: 'Авиаработы', id: 2, name: 'flightPurpose' },
  { item: 'Коммерческие перевозки', id: 3, name: 'flightPurpose' },
  { item: 'Учебно-тренировочные полеты', id: 4, name: 'flightPurpose' },
];

export const NUMBER_SUMM = [
  {
    label: '1000000',
    value: '1000000',
  },
  {
    label: '2000000',
    value: '2000000',
  },
  {
    label: '3000000',
    value: '3000000',
  },
];

export const DEF_FACE = {
  item1: 'Экстренные медицинские расходы (200000 на 1 страховой случай)',
  item2: 'Личные вещи (200000 на 1 страховой случай)',
};

export const PAYMENT_AVIATION = [
  {
    label: 'Оплата сразу',
    value: 'ONE',
  },
  {
    label: 'Рассрочка 3 месяца',
    value: 'THREE',
  },
  {
    label: 'Рассрочка 6 месяцев',
    value: 'SIX',
  },
];
