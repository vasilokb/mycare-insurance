// export interface IFormHouseInsurance {
//   individualId: string;
//   address: {
//     country: string;
//     region: string;
//     district: string;
//     city: string;
//     street: string;
//     houseNumber: string;
//     buildNumber: string;
//   };
//   houseProperty: {
//     walls: string;
//     flatBirth: string;
//     location: string;
//     program: string;
//   };
//   propertyInsurance: {
//     cost: string;
//     insuranceStartDate: Date;
//     insuranceEndDate: Date;
//     sumInsured: number;
//     paymentSum: number | string;
//   };

// cityFlat?: string;
// date0fBirth?: Date;
// oldBuilding?: string;
// paymentFrequency?: string;
// }

export interface IFormAutoInsurance {
  individualId: string;
  country: string;
  region: string;
  district: string;
  city: string;
  street: string;
  houseNumber: string;
  buildNumber: string;
  apartmentNumber: string;
  square: number;
  costOfProperty: number;
  costOfFinishing: number;
  flatBirth: number;
  usage: string;
  thirdLiability: boolean;
  walls: string;
  propertyType: string;
  cost: number;
  insuranceStartDate: string;
  insuranceEndDate: string;
  sumInsured: number;
  paymentSum: number;
  insuranceStatus: string;
  paymentFrequency: string;
  risksTheft: true;
  risksFire: false;
  risksFlooding: false;
  risksDisasters: true;
  documents: string;
}
