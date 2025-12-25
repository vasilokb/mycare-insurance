import {
  IAvationProgram,
  ITravelProgram,
  TAviationAirCraftType,
  TFlightPurpose,
  TTravelCountry,
  TTravelInstalment,
  TTravelSport,
} from './types';

export const travelApiUrl = 'http://172.17.1.36:7006/api/v1/travel-service/';

export const travelInstalment: Record<TTravelInstalment, string> = {
  ONE: '1 платёж (при незаполнении)',
  THREE: '3 платежа в течение 3х месяцев',
  SIX: '6 платежей в течение 6 месяцев',
};

export const travelCountry: Record<TTravelCountry, string> = {
  EUR: 'Азербайджан, Албания, Андорра, Армения, Беларусь, Болгария, Венгрия, Греция, Грузия, Дания, Ирландия, Исландия, Испания, Италия, Кипр, Люксембург, Македония, Мальта, Нидерланды, Норвегия, Португалия, Россия, Румыния, Словакия, Словения, Финляндия, Франция, Хорватия, Черногория, Чехия',
  AS: 'Абхазия, Бахрейн, Вьетнам, Израиль, Индия, Индонезия, Иордания, Казахстан, Камбоджа, Катар, Китай, Лаос, Малайзия, Мальдивы, Мьянма,  Непал, ОАЭ, Сингапур,, Тайланд, Турция, Узбекистан, Филиппины, Шри-Ланка, Южная, Корея, Япония',
  AFR: 'Египет, Кения, Маврикий, Марокко, Сейшелы, Танзания, Тунис',
  AM: 'Доминикана, Коста-Рика, Куба, Мексика, Панама, Ямайка, Венесуэла, Чили',
};

export const travelSport: Record<TTravelSport, string> = {
  NONE: 'нет',
  CLIMBING: 'альпинизм',
  BASKETBALL: 'баскетбол',
  WAKEBOARDING: 'вейкборд',
  WATER_POLO: 'водное поло',
  VOLLEYBALL: 'волейбол',
  CYCLING: 'езда на велосипеде',
  SKIING: 'катание на лыжах',
  KITING: 'кайтинг',
  SURFING: 'серфинг',
  SNOWBOARDING: 'сноубординг',
  TREKKING: 'трекинг',
  OTHER: 'другой спорт',
};

export const aviationAirCraftType: Record<TAviationAirCraftType, string> = {
  SLA: 'сверхлёгкое ВС',
  LA: 'лёгкое ВС',
  OTHER: 'другое ВС',
};

export const aviationFlightPurpose: Record<TFlightPurpose, string> = {
  AON: 'авиация общего назначения',
  AWORK: 'авиаработы',
  COMMERC: 'коммерческие перевозки',
  TRAIN: 'учебно-тренировочные полёты',
};

export const travelProgramm = {
  medicalCost: 'Медицинские расходы',
  medicalTransportation: 'Медицинская транспортировка',
  deathRepatriation: 'Репатриация в случае смерти',
  emergStomatology: 'Экстренная стоматология',
  transportCost: 'Транспортные расходы',
  urgentMessages: 'Оплата срочных сообщений',
  lostDocuments: 'Потеря и похищение документов',
  legalSupport: 'Юридическая помощь',
  baggage: 'Страхование багажа',
  thirdLiability: 'Ответственность перед третьими лицами',
  observation: 'Обсервация',
} as Record<keyof ITravelProgram, string>;

export const travelOptionPack = {
  cancellation: 'Отмена поездки',
  accident: 'Страхование от несчастного случая',
  personalItem: 'Страхование личных вещей',
  apartment: 'Страхование квартиры на время путешествия',
  pregnancyComplication: 'Страхование на случай осложнения беременности',
} as Record<keyof ITravelProgram['optionsPack'], string>;

export const aviationProgramm = {
  pilotQualification: 'Соответствие квалификации пилота требованиям',
  personalItems: 'Страхование личных вещей',
  medicalExpenses: 'Страхование расходов на неотложную медицинскую помощь',
} as Record<keyof IAvationProgram & keyof IAvationProgram['peopleOnBoard'], string>;
