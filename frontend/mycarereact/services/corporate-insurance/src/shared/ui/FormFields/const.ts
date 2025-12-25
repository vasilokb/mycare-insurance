export const FORM_FIELD_LABELS = {
  firstName: 'Имя',
  middleName: 'Отчество',
  lastName: 'Фамилия',
  dateOfBirth: 'Дата рождения',
  gender: 'Пол',
  phoneNumber: 'Номер телефона',
  email: 'Email',

  country: 'Страна',
  region: 'Регион',
  city: 'Город',
  district: 'Район',
  street: 'Улица',
  houseNumber: 'Дом',
  buildNumber: 'Корпус',
  apartNumber: 'Квартира',

  documentNum: 'Номер паспорта',
  nameFacilityIssued: 'Кем выдан ',
  dateIssuedDocument: 'Дата выдачи ',

  insuranceStartDate: 'Дата начала',
  insuranceEndDate: 'Дата окончания',

  agreement: 'Даю согласие на сбор и обработку персональных данных',

  isMiddleName: 'Есть отчество',
  IAmInsured: 'Являюсь застрахованным',

  insuranceCity: 'Местонахождение',
  insuranceType: 'Тип объекта',
  constructionSquare: 'Площадь помещения (м2)',
  insuranceSum: 'Страховая сумма объекта (₽)',

  cargoCost: 'Стоимость груза (₽)',
  cargoType: 'Тип груза',
  regionDelivery: 'Регион доставки',
  transportType: 'Тип доставки',
  yearOfConstruction: 'Год постройки',
  buildingsSquare: 'Площадь здания (м2)',
  typeOffice: 'Тип коммерческой недвижимости',
};

export const GENDER_OPTIONS = [
  { value: 'MALE', label: 'Мужской' },
  { value: 'FEMALE', label: 'Женский' },
];

export const TYPE_RISK: Record<string, string> = {
  fire: 'Пожар',
  water: 'Затопление',
};
