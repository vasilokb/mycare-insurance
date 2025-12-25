export interface IFormCargoInsurance {
  companyId: string;
  cost: number;
  insurancePeriod: {
    insuranceStartDate: string;
    insuranceEndDate: string;
  };
  paymentFrequency: string;
  paymentSum: number;
  typePeriod: string;
  cargoCost: number;
  cargoType: string;
  regionDelivery: string;
  transportType: string;
}

export interface IRequestCargoBody {
  riskInsurance: {
    companyId: string;
    cost: number;
    startDate: string;
    endDate: string;
    paymentFrequency: string;
    paymentSum: number;
    sumInsured: number;
  };
  cargoInsurance: {
    cargoType: string;
    deliveryRegion: string;
    cargoCost: number;
    transportType: string;
    cargoPeriod: string;
  };
}
