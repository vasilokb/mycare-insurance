export const cargoTypeMap: Record<string, number> = {
  STANDART: 1.0,
  OVERSIZED: 1.1,
  PERISHABLE: 1.3,
  DANGEROUS: 1.5,
};

export const regionMap: Record<string, number> = {
  RF: 1,
  EAEU: 1.1,
  CHINA: 1.2,
};

export const transportMap: Record<string, number> = {
  RAILWAY: 1,
  AIR: 1.1,
  AUTOMOBILE: 1.2,
  COMBINED: 1.3,
};

const paymentFrequencyMap = {
  12: 1,
  6: 2,
  3: 4,
  1: 12,
};

interface ComposeForPrice {
  cargoType: string;
  regionDelivery: string;
  transportType: string;
  paymentFrequency: number;
}

export const getPrice = (cargoCost: number, composeForPrice: ComposeForPrice) => {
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
