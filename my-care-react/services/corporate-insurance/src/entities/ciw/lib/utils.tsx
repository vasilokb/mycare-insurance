export const getSquareCoefficient = (square: number): number => {
  const div = square / 200;
  const res = Number.isInteger(div) ? div - 1 : div;
  return 1 + Math.floor(res) / 10;
};

export const riskMap: Record<string, number> = {
  Базовый: 1,
  Полный: 1.1,
  Максимальный: 1.2,
};

export const cityMap: Record<string, number> = {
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

const paymentFrequencyMap = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

/*eslint max-params: ["error", 5]*/
export const getSum = (
  risk: string,
  city: string,
  squareWork: number,
  insuranceSumObject: number,
  paymentFrequency: number
) => {
  const typedPaymentFrequency = paymentFrequency as keyof typeof paymentFrequencyMap;

  const sum =
    (insuranceSumObject *
      0.005 *
      (riskMap[risk] * cityMap[city] * getSquareCoefficient(squareWork))) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(2);
};
