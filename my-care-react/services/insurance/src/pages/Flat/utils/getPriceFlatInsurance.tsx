export const cityMap: Record<string, number> = {
  Москва: 2.5,
  'Санкт-Петербург': 2,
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

export const priceFlatMap: Record<string, number> = {
  '100000.00': 1,
  '200000.00': 1.2,
  '300000.00': 1.5,
};

export const priceFinishingMap: Record<string, number> = {
  '400000.00': 1,
  '500000.00': 1.2,
  '1000000.00': 1.5,
};

const getAgeCoefficient = (age: number) => {
  if (age <= 1969) {
    return 1.2;
  } else if (age <= 1999) {
    return 1.1;
  } else {
    return 1;
  }
};

const paymentFrequencyMap: Record<number, number> = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

type getSumCarObject = {
  squareFlat: number;
  cityFlat: string;
  flatBirth: Date;
  priceFlat: string;
  paymentFrequency: number;
  priceFinishing: string;
  riskFlatLength: number;
};
export const getPriceFlatInsurance = ({
  cityFlat,
  squareFlat,
  flatBirth,
  priceFlat,
  paymentFrequency,
  priceFinishing,
  riskFlatLength,
}: getSumCarObject) => {
  const baseInsurancePrice = 3000;
  const typedCity = cityMap[cityFlat];
  const coefficientPriceFinishing = priceFinishingMap[priceFinishing];
  const coefficientPriceFlat = priceFlatMap[priceFlat];
  const ageCoefficient = getAgeCoefficient(Number(flatBirth.getFullYear()));
  const riskCoefficient = 1 + (riskFlatLength - 1) / 10;

  const sum =
    (baseInsurancePrice *
      squareFlat *
      (coefficientPriceFinishing + coefficientPriceFlat) *
      (typedCity + ageCoefficient) *
      riskCoefficient) /
    paymentFrequencyMap[paymentFrequency];
  return sum.toFixed(2);
};
