export interface IFormCiwInsurance {
  companyId: string;
  cost: number;
  insurancePeriod: {
    insuranceStartDate: string;
    insuranceEndDate: string;
  };
  paymentFrequency: string;
  paymentSum: number;
  insuranceType: string;
  insuranceCity: string;
  insuranceSum: number;
  typeRisk: string;
  insuranceSquare: number;
}

export interface IRequestCiwBody {
  riskInsurance: {
    companyId: string;
    cost: number;
    startDate: string;
    endDate: string;
    paymentFrequency: string;
    paymentSum: number;
    sumInsured: number;
  };
  constructionInstallation: {
    constructionType: string;
    constructionRegion: string;
    constructionCost: number;
    constructionRiskType: string;
    constructionSquare: number;
  };
}
