export const cityMap: Record<string, number> = {
  Москва: 2.5,
  'Санкт-Петербург': 2.4,
  'Нижний Новгород': 2.2,
  Екатеринбург: 2.2,
  Новосибирск: 2.2,
  'Ростов-на-Дону': 2.2,
  Казань: 2.2,
  Саратов: 2.2,
  Самара: 2.2,
  Челябинск: 2.2,
  Красноярск: 1,
  Хабаровск: 1,
  Владивосток: 1,
};

export const locationMap: Record<string, number> = {
  'Центр города': 1.1,
  Пригород: 1,
  'Окраина город': 1.2,
  'Удаленные районы': 1.5,
};

export const priceFinishingMap: Record<string, number> = {
  Кирпич: 1.2,
  Смешаный: 1.5,
  Дерево: 1.7,
};
export const priceOldHouseMap: Record<string, number> = {
  'До 5 лет': 1,
  'Старее 5 лет': 1.2,
  'Старее 10 лет': 1.5,
  'Старее 20 лет': 2.0,
};

export const programMap: Record<string, number> = {
  БАЗОВАЯ: 50000,
  ПОЛНАЯ: 105000,
  МАКСИМАЛЬНАЯ: 170000,
};

const getAgeCoefficient = (age: number) => {
  const today = new Date().getFullYear();
  const sub = today - age;

  if (sub <= 50) {
    return 1.2;
  } else if (sub <= 60) {
    return 2.0;
  } else {
    return 2.5;
  }
};

const paymentFrequencyMap: Record<string, number> = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

export type Props = {
  dateOfBirth: Date;
  cityFlat: string;
  walls: string;
  location: string;
  oldBuilding: string;
  program: string;
  paymentFrequency: string;
};

export function getPriceHouseInsurance({
  dateOfBirth,
  cityFlat,
  walls,
  location,
  oldBuilding,
  program,
  paymentFrequency,
}: Props) {
  const typedCity = cityMap[cityFlat];
  const coefficientPriceFinishing = priceFinishingMap[walls];
  const coefficientLocation = locationMap[location];
  const ageCoefficient = getAgeCoefficient(Number(dateOfBirth.getFullYear()));
  const ageHouse = priceOldHouseMap[oldBuilding];

  const sum =
    ((ageCoefficient + typedCity + coefficientLocation + coefficientPriceFinishing + ageHouse) *
      programMap[program]) /
    paymentFrequencyMap[paymentFrequency];
  return sum.toFixed(2);
}
