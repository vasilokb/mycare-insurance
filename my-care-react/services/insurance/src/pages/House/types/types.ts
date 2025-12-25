export interface IFormHouseInsurance {
  individualId: string;
  address: {
    country: string;
    region: string;
    district: string;
    city: string;
    street: string;
    houseNumber: string;
    buildNumber: string;
  };
  houseProperty: {
    walls: string;
    flatBirth: string;
    location: string;
    program: string;
  };
  propertyInsurance: {
    cost: string;
    insuranceStartDate: any;
    insuranceEndDate: any;
    sumInsured: number;
    paymentSum: number | string;
  };

  cityFlat?: string;
  date0fBirth?: any;
  oldBuilding?: string;
  paymentFrequency?: string;
}
