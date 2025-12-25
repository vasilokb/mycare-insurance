const getTariffOfProgram = (program: string) => {
  switch (program) {
    case 'BASIC':
      return 300;
    case 'COMPREHENSIVE':
      return 500;
    default:
      return 700;
  }
};

export const getDayBetweenDate = (from: string | Date, to: string | Date): number => {
  const millisecondsInDay = 1000 * 3600 * 24;

  const fromDate = new Date(from);
  const toDate = new Date(to);

  if (isNaN(fromDate.getTime()) || isNaN(toDate.getTime())) {
    throw new Error('Invalid date format provided.');
  }

  return (toDate.getTime() - fromDate.getTime()) / millisecondsInDay;
};

export const carCountryRegistrationMap: Record<string, number> = {
  'Москва, Санкт-Петербург': 1,
  'Столицы регионов': 1.5,
  'Другие города': 1.75,
};

export const typeInsuranceMap: Record<string, number> = {
  CASCO: 300,
  OSAGO: 500,
  GREEN: 700,
  BLUE: 700,
};

const getAgeCoefficient = (age: number) => {
  if (age <= 2009) {
    return 3;
  } else if (age <= 2019) {
    return 2;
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

type getSumCarObject = {
  carBirth: number;
  carCountryRegistration: string;
  typeInsurance: string;
  autoTypes: string;
  paymentFrequency: number;
  dateDeparture: string;
  dateReturn: string;
};
export const getSumCarInsurance = (objCarInsurance: getSumCarObject) => {
  const typedPaymentFrequency =
    objCarInsurance.paymentFrequency as keyof typeof paymentFrequencyMap;
  const typedCity = carCountryRegistrationMap[objCarInsurance.carCountryRegistration];
  const programCoefficient = getTariffOfProgram(objCarInsurance.autoTypes);
  const ageCoefficient = getAgeCoefficient(Number(objCarInsurance.carBirth));

  const sum =
    ((ageCoefficient + typedCity + programCoefficient) *
      typeInsuranceMap[objCarInsurance.typeInsurance]) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(2);
};
