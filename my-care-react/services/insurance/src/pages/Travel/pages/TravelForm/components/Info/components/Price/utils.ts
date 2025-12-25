import { PROGRAMS } from '../../const';
export const COUNTRY_TRAVEL: Record<string, number> = {
  Армения: 2.5,
  Азербайджан: 2.5,
  Албания: 2.5,
  Андорра: 2.5,
  Беларусь: 2.5,
  Болгария: 2.5,
  Венгрия: 2.5,
  Греция: 2.5,
  Грузия: 2.5,
  Дания: 2.5,
  Ирландия: 2.5,
  Исландия: 2.5,
  Испания: 2.5,
  Италия: 2.5,
  Кипр: 2.5,
  Люксембург: 2.5,
  Македония: 2.5,
  Мальта: 2.5,
  Нидерланды: 2.5,
  Норвегия: 2.5,
  Португалия: 2.5,
  Россия: 2.5,
  Румыния: 2.5,
  Словакия: 2.5,
  Словения: 2.5,
  Финляндия: 2.5,
  Франция: 2.5,
  Хорватия: 2.5,
  Черногория: 2.5,
  Чехия: 2.5,

  Абхазия: 2.4,
  Бахрейн: 2.4,
  Вьетнам: 2.4,
  Израиль: 2.4,
  Индия: 2.4,
  Индонезия: 2.4,
  Иордания: 2.4,
  Казахстан: 2.4,
  Камбоджа: 2.4,
  Катар: 2.4,
  Китай: 2.4,
  Лаос: 2.4,
  Малайзия: 2.4,
  Мальдивы: 2.4,
  'Мьянма (Бирма)': 2.4,
  Непал: 2.4,
  ОАЭ: 2.4,
  Сингапур: 2.4,
  Тайланд: 2.4,
  Турция: 2.4,
  Узбекистан: 2.4,
  Филиппины: 2.4,
  'Шри-Ланка': 2.4,
  'Южная Корея': 2.4,
  Япония: 2.4,

  Египет: 2.2,
  Кения: 2.2,
  Маврикий: 2.2,
  Марокко: 2.2,
  Сейшелы: 2.2,
  Танзания: 2.2,
  Тунис: 2.2,

  Доминикана: 2.6,
  'Коста-Рика': 2.6,
  Куба: 2.6,
  Мексика: 2.6,
  Панама: 2.6,
  Ямайка: 2.6,
  Венесуэла: 2.6,
  Чили: 2.6,
};

export const getAgeCoef = (insuredBirthDate: Date): number => {
  const insuredAge = new Date().getFullYear() - insuredBirthDate.getFullYear();
  if (insuredAge <= 1) return 4;
  if (insuredAge <= 17) return 2;
  if (insuredAge <= 49) return 1;
  if (insuredAge <= 59) return 2;
  if (insuredAge <= 69) return 3;
  return 3;
};

export const getCountryCoef = (visitCountry: string): number => {
  return COUNTRY_TRAVEL[visitCountry];
};

export const getVisitDuration = (visitStartDate: Date, visitEndDate: Date): number => {
  return (visitEndDate.getTime() - visitStartDate.getTime()) / (1000 * 60 * 60 * 24);
};

export const getProgramCoef = (program: string): number => {
  return PROGRAMS[program];
};
