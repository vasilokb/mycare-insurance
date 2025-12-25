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
const getRiskCoef = (typeFire: boolean, typeWater: boolean): number => {
  if (typeFire && typeWater) {
    return 1.1;
  } else {
    return 1;
  }
};

export const officeMap: Record<string, number> = {
  Офис: 1.1,
  'Торговые помещения (Магазины)': 1.2,
  'Производственные помещения': 1.3,
  Склад: 1.4,
  'Помещения для досуга (Бары,рестораны,кафе,караоке и тд)': 1.5,
};

const paymentFrequencyMap: Record<string, number> = {
  '12': 1,
  '6': 2,
  '3': 4,
  '1': 12,
};

type Props = {
  typeRiskFire: boolean;
  typeRiskWater: boolean;
  city: string;
  typeOffice: string;
  insuranceSumMoveable: string;
  insuranceSquare: string;
  paymentFrequency: string;
};
export const getCommercialPrice = ({
  typeRiskFire,
  typeRiskWater,
  city,
  typeOffice,
  insuranceSumMoveable,
  insuranceSquare,
  paymentFrequency,
}: Props) => {
  const typedPaymentFrequency = paymentFrequency as keyof typeof paymentFrequencyMap;
  const typedCity = cityMap[city];
  const typedOffice = officeMap[typeOffice];
  const baseSum = 3000;
  const insuranceSum =
    baseSum *
    Number(insuranceSquare) *
    (typedCity + getRiskCoef(typeRiskFire, typeRiskWater) + typedOffice);
  const sum =
    ((insuranceSum + Number(insuranceSumMoveable)) * 0.004) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(2);
};
