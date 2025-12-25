export const cargoTypeMap = {
  standart: 1.0,
  oversized: 1.1,
  perishable: 1.3,
  dangerous: 1.5,
};
export const regionMap = {
  RF: 1,
  EAEU: 1.1,
  China: 1.2,
};

export const transportMap = {
  railway: 1,
  air: 1.1,
  automobile: 1.2,
  combined: 1.3,
};

const paymentFrequencyMap = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

export const getPrice = (cargoCost: number, composeForPrice: object) => {
  const { cargoType, regionDelivery, transportType, paymentFrequency } = composeForPrice;
  const typedPaymentFrequency = paymentFrequency as keyof typeof paymentFrequencyMap;

  const cargoTypeCoefficient = cargoTypeMap[cargoType];
  const regionDeliveryCoefficient = regionMap[regionDelivery];
  const transportTypeCoefficient = transportMap[transportType];

  const sum =
    (cargoCost *
      0.005 *
      (cargoTypeCoefficient * regionDeliveryCoefficient * transportTypeCoefficient)) /
    paymentFrequencyMap[typedPaymentFrequency];
  return sum.toFixed(2);
};
