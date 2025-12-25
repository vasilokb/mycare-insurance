const titles = ['месяц', 'месяца', 'месяцев'];

export const createCorrectMonth = (num: number) => {
  const cases = [2, 0, 1, 1, 1, 2];
  return `${titles[num % 100 > 4 && num % 100 < 20 ? 2 : cases[num % 10 < 5 ? num % 10 : 5]]}`;
};

export const getCurrentProgram = (
  dentalCare: boolean,
  emergencyHospitalization: boolean,
  emergencyMedicalCare: boolean
) => {
  if (dentalCare && emergencyHospitalization && emergencyMedicalCare) {
    return 'Максимальный';
  } else if (emergencyHospitalization && emergencyMedicalCare) {
    return 'Полный';
  }
  return 'Базовый';
};

const getTariffOfProgram = (program: string) => {
  switch (program) {
    case 'Максимальный':
      return 17000;
    case 'Полный':
      return 15500;
    default:
      return 11810;
  }
};

export const cityMap = {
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
  Красноярск: 2.6,
  Хабаровск: 2.6,
  Владивосток: 2.6,
};

const getCityCoefficient = (city: keyof typeof cityMap) => {
  return cityMap[city];
};

const getAgeCoefficient = (age: number) => {
  if (age < 1) {
    return 5;
  } else if (age < 18) {
    return 2;
  } else if (age < 50) {
    return 1.2;
  } else if (age < 60) {
    return 2;
  } else if (age < 70) {
    return 2.5;
  }
  return null;
};

const paymentFrequencyMap = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

export const getSum = (program: string, city: string, age: number, paymentFrequency: number) => {
  const typedPaymentFrequency = paymentFrequency as keyof typeof paymentFrequencyMap;
  const typedCity = city as keyof typeof cityMap;
  const tariffOfProgram = getTariffOfProgram(program);
  const cityCoefficient = getCityCoefficient(typedCity);
  const ageCoefficient = getAgeCoefficient(age);

  const sum =
    ((cityCoefficient + ageCoefficient) * tariffOfProgram) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(0);
};
