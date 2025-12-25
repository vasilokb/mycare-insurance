import { TInsuranceStatus, TPaymentFrequency, TPaymentStatus, TProgramType } from '../../types';

export type TRiskProgramType = 'CONSTR' | 'CARGO' | 'RESPONSIBILITY';

// CONSTRUCTION
export type TConstructionType =
  | 'AN_OBJECT_OF_UNFINISHED_CONSTRUCTION'
  | 'CONSTRUCTION_SITES'
  | 'RESIDENTIAL_BUILDINGS'
  | 'NON_RESIDENTIAL_BUILDINGS';

export type TConstructionRegion = 'REPUBLIC' | 'EDGE' | 'REGION' | 'CITY';

// CARGO
export type TCargoType = 'STANDART' | 'OVERSIZED' | 'PERISHABLE' | 'DANGEROUS';
export type TCargoRegion = 'RF' | 'EAEU' | 'CHINA';
export type TCargoTransportType = 'RAILWAY' | 'AIR' | 'AUTOMOBILE' | 'COMBINED';
export type TCargoPeriod = 'ONE_TIME' | 'MANY_TIME';

export interface ICiw {
  constructionId: string;
  riskInsuranceId: string;
  constructionType: TConstructionType;
  square: number;
  costObjectType: number;
  constructionRegion: TConstructionRegion;
  constructionRiskType: TProgramType;
}

export interface ICargo {
  cargoId: string;
  riskInsuranceId: string;
  cargoType: TCargoType;
  deliveryRegion: TCargoRegion;
  cargoCost: number;
  transportType: TCargoTransportType;
  cargoPeriod: TCargoPeriod;
}

export interface IRiskInsurance {
  riskInsuranceId: string;
  companyId: string;
  cost: number;
  creationDate: string;
  startDate: string;
  endDate: string;
  insuranceStatus: TInsuranceStatus;
  parentInsuranceId: string;
  rejectionReport: string;
  sumInsured: number;
  paymentFrequency: TPaymentFrequency;
  paymentSum: number;
  programType: TRiskProgramType;
}

export interface IRiskClaim {
  claimId: string;
  riskAgreementId: string;
  claimAmount: number;
  descriptionOfDamage: string;
  dateOfIncident: string;
  dateOfClaim: string;
  claimStatus: string;
  reasonForRejection: string;
}

export interface IRiskAgreement {
  riskAgreementId: string;
  riskInsuranceId: string;
  date: string;
  isActive: string;
  paymentStatus: TPaymentStatus;
  agreementNumber: string;
}

export type TRiskInsurance = IRiskAgreement | IRiskClaim | IRiskInsurance;
