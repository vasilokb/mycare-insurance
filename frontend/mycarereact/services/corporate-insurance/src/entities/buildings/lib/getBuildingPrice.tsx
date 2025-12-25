export const cityMap = {
  Москва: 2.5,
  'Санкт-Петербург': 2,
  'Нижний Новгород': 1.2,
  Екатеринбург: 1.2,
  Новосибирск: 1.2,
  'Ростов-на-Дону': 1.2,
  Казань: 1.2,
  Саратов: 1.2,
  Самара: 1.2,
  Челябинск: 1.2,
  Красноярск: 1.5,
  Хабаровск: 1.5,
  Владивосток: 1.5,
};
const getRiskCoef = (typeFire: boolean, typeWater: boolean): number => {
  if (typeFire && typeWater) {
    return 1.1;
  } else {
    return 1;
  }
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

const paymentFrequencyMap = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

/*eslint max-params: ["error", 6]*/
export const getBuildingPrice = (
  typeRiskFire: boolean,
  typeRiskWater: boolean,
  city: string,
  squareWork: number,
  yearOfConstruction: number,
  paymentFrequency: number
) => {
  const typedPaymentFrequency = paymentFrequency as keyof typeof paymentFrequencyMap;
  const typedCity = city as keyof typeof cityMap;
  const sum =
    (0.004 *
      (3000 *
        squareWork *
        (cityMap[typedCity] +
          getAgeCoefficient(new Date(yearOfConstruction).getFullYear()) +
          getRiskCoef(typeRiskFire, typeRiskWater)))) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(2);
};
