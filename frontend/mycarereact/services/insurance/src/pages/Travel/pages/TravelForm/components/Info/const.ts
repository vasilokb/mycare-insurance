import type { Service, AdditionalServices } from './types';

export const SERVICES: Service[] = [
  // BASIC
  {
    label: 'Медицинские расходы',
    name: 'medicalExpenses',
  },
  {
    label: 'Медицинская транспортировка',
    name: 'medicalTransportation',
  },
  {
    label: 'Репатриация',
    name: 'repatriation',
  },
  {
    label: 'Транспортные расходы',
    name: 'transportationExpenses',
  },
  {
    label: 'Отправка срочных сообщений',
    name: 'urgentMessages',
  },
  // CLASSIC
  {
    label: 'Экстренная стоматология',
    name: 'emergencyDentalCare',
  },
  {
    label: 'Потеря и похищение документов',
    name: 'documentLoss',
  },
  {
    label: 'Юридическая помощь',
    name: 'legalAssistance',
  },
  {
    label: 'Ответственность перед третьими лицами',
    name: 'thirdPartyLiability',
  },
  // MAXIMUM
  {
    label: 'Страхование багажа',
    name: 'luggageInsurance',
  },
  {
    label: 'Обсервация',
    name: 'observation',
  },
];

export const ADDITIONAL_SERVICES: AdditionalServices[] = [
  {
    label: 'Отмена поездки',
    name: 'cancelVisit',
  },
  {
    label: 'Несчастный случай',
    name: 'accident',
  },
  {
    label: 'Страхование личных вещей',
    name: 'personalBelongings',
  },
  {
    label: 'Страхование квартиры на время путешествия',
    name: 'apartment',
  },
  {
    label: 'На случай осложнения беременности',
    name: 'pregnancyComplication',
  },
];

export const BASIC_SERVICES = [
  {
    label: 'Медицинские расходы',
    name: 'medicalExpenses',
  },
  {
    label: 'Медицинская транспортировка',
    name: 'medicalTransportation',
  },
  {
    label: 'Репатриация',
    name: 'repatriation',
  },

  {
    label: 'Транспортные расходы',
    name: 'transportationExpenses',
  },
  {
    label: 'Отправка срочных сообщений',
    name: 'urgentMessages',
  },
];

export const CLASSIC_SERVICES = [
  {
    label: 'Потеря и похищение документов',
    name: 'documentLoss',
  },
  {
    label: 'Юридическая помощь',
    name: 'legalAssistance',
  },
  {
    label: 'Экстренная стоматология',
    name: 'emergencyDentalCare',
  },
  {
    label: 'Ответственность перед третьими лицами',
    name: 'thirdPartyLiability',
  },
];

export const MAXIMUM_SERVICES = [
  {
    label: 'Страхование багажа',
    name: 'luggageInsurance',
  },
  {
    label: 'Обсервация',
    name: 'observation',
  },
];

export const PROGRAMS: Record<string, number> = {
  BASIC: 300,
  CLASSIC: 500,
  MAXIMUM: 700,
};
export const PAYMENT_FREQUENCIES_TRAVEL = [
  {
    label: 'Рассрочка на 3 месяца',
    value: '3 платёжа',
  },
  {
    label: 'Рассрочка на 6 месяца',
    value: '2 платёжа',
  },
  {
    label: 'Сразу',
    value: '1 платёж',
  },
];

export const TYPE_SPORT = [
  { label: 'Альпинизм', value: 'Альпинизм' },
  { label: 'Баскетбол', value: 'Баскетбол' },
  { label: 'Вейкборд', value: 'Вейкборд' },
  { label: 'Водное поло', value: 'Водное поло' },
  { label: 'Волейбол', value: 'Волейбол' },
  { label: 'Езда на велосипеде', value: 'Езда на велосипеде' },
  { label: 'Катание на лыжах', value: 'Катание на лыжах' },
  { label: 'Кайтинг', value: 'Кайтинг' },
  { label: 'Серфинг', value: 'Серфинг' },
  { label: 'Сноубординг', value: 'Сноубординг' },
  { label: 'Другой спорт', value: 'Другой спорт' },
];

export const COUNTRY_TRAVEL: Array<{ label: string; value: string }> = [
  {
    label: 'Абхазия',
    value: 'Абхазия',
  },
  {
    label: 'Доминикана',
    value: 'Доминикана',
  },
  {
    label: 'Армения',
    value: 'Армения',
  },
  {
    label: 'Азербайджан',
    value: 'Азербайджан',
  },
  {
    label: 'Албания',
    value: 'Албания',
  },
  {
    label: 'Андорра',
    value: 'Андорра',
  },
  {
    label: 'Беларусь',
    value: 'Беларусь',
  },
  {
    label: 'Болгария',
    value: 'Болгария',
  },
  {
    label: 'Венгрия',
    value: 'Венгрия',
  },
  {
    label: 'Греция',
    value: 'Греция',
  },
  {
    label: 'Грузия',
    value: 'Грузия',
  },
  {
    label: 'Дания',
    value: 'Дания',
  },
  {
    label: 'Ирландия',
    value: 'Ирландия',
  },
  {
    label: 'Исландия',
    value: 'Исландия',
  },
  {
    label: 'Испания',
    value: 'Испания',
  },
  {
    label: 'Италия',
    value: 'Италия',
  },
  {
    label: 'Кипр',
    value: 'Кипр',
  },
  {
    label: 'Люксембург',
    value: 'Люксембург',
  },
  {
    label: 'Македония',
    value: 'Македония',
  },
  {
    label: 'Мальта',
    value: 'Мальта',
  },
  {
    label: 'Нидерланды',
    value: 'Нидерланды',
  },
  {
    label: 'Норвегия',
    value: 'Норвегия',
  },
  {
    label: 'Португалия',
    value: 'Португалия',
  },
  {
    label: 'Россия',
    value: 'Россия',
  },
  {
    label: 'Румыния',
    value: 'Румыния',
  },
  {
    label: 'Словакия',
    value: 'Словакия',
  },
  {
    label: 'Словения',
    value: 'Словения',
  },
  {
    label: 'Финляндия',
    value: 'Финляндия',
  },
  {
    label: 'Франция',
    value: 'Франция',
  },
  {
    label: 'Хорватия',
    value: 'Хорватия',
  },
  {
    label: 'Черногория',
    value: 'Черногория',
  },
  {
    label: 'Чехия',
    value: 'Чехия',
  },
  {
    label: 'Бахрейн',
    value: 'Бахрейн',
  },
  {
    label: 'Вьетнам',
    value: 'Вьетнам',
  },
  {
    label: 'Израиль',
    value: 'Израиль',
  },
  {
    label: 'Индия',
    value: 'Индия',
  },
  {
    label: 'Индонезия',
    value: 'Индонезия',
  },
  {
    label: 'Иордания',
    value: 'Иордания',
  },
  {
    label: 'Казахстан',
    value: 'Казахстан',
  },
  {
    label: 'Камбоджа',
    value: 'Камбоджа',
  },
  {
    label: 'Катар',
    value: 'Катар',
  },
  {
    label: 'Китай',
    value: 'Китай',
  },
  {
    label: 'Лаос',
    value: 'Лаос',
  },
  {
    label: 'Малайзия',
    value: 'Малайзия',
  },
  {
    label: 'Мальдивы',
    value: 'Мальдивы',
  },
  {
    label: 'Мьянма (Бирма)',
    value: 'Мьянма (Бирма)',
  },
  {
    label: 'Непал',
    value: 'Непал',
  },
  {
    label: 'ОАЭ',
    value: 'ОАЭ',
  },
  {
    label: 'Сингапур',
    value: 'Сингапур',
  },
  {
    label: 'Тайланд',
    value: 'Тайланд',
  },
  {
    label: 'Турция',
    value: 'Турция',
  },
  {
    label: 'Узбекистан',
    value: 'Узбекистан',
  },
  {
    label: 'Филиппины',
    value: 'Филиппины',
  },
  {
    label: 'Шри-Ланка',
    value: 'Шри-Ланка',
  },
  {
    label: 'Южная Корея',
    value: 'Южная Корея',
  },
  {
    label: 'Япония',
    value: 'Япония',
  },
  {
    label: 'Египет',
    value: 'Египет',
  },
  {
    label: 'Кения',
    value: 'Кения',
  },
  {
    label: 'Маврикий',
    value: 'Маврикий',
  },
  {
    label: 'Марокко',
    value: 'Марокко',
  },
  {
    label: 'Сейшелы',
    value: 'Сейшелы',
  },
  {
    label: 'Танзания',
    value: 'Танзания',
  },
  {
    label: 'Тунис',
    value: 'Тунис',
  },
  {
    label: 'Коста-Рика',
    value: 'Коста-Рика',
  },
  {
    label: 'Куба',
    value: 'Куба',
  },
  {
    label: 'Мексика',
    value: 'Мексика',
  },
  {
    label: 'Панама',
    value: 'Панама',
  },
  {
    label: 'Ямайка',
    value: 'Ямайка',
  },
  {
    label: 'Венесуэла',
    value: 'Венесуэла',
  },
  {
    label: 'Чили',
    value: 'Чили',
  },
];
