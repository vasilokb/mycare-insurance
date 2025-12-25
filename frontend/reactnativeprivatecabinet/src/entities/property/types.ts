import { IAddress, TInsuranceStatus, TPaymentFrequency, TPaymentStatus } from '../../types';

export type TPropertyType =
  | 'HOUSE_PROPERTY'
  | 'APARTMENT_PROPERTY'
  | 'COMMERCIAL_PROPERTY'
  | 'BUILDING_PROPERTY';
export type TPropertyWallMaterial = 'WOODEN' | 'BRICK' | 'FERROCONCRETE' | 'GKBLOCK' | 'MIXED';
export type TPropertyUsageType =
  | 'SELF'
  | 'FOR_RENT'
  | 'PERSONAL_NON_RESIDENTIAL'
  | 'OFFICE'
  | 'RETAIL'
  | 'PRODUCTION'
  | 'STOCK'
  | 'ENTERTAINMENT';

export interface IProperty {
  propertyId: string; // id
  square: number; // площадь
  costOfProperty: number; // Стоимость внутренного имущества
  costOfFinishing: number; // Стоимость отделки
  yearBuild: number; // год постройки объекта недвижимости
  propertyType: TPropertyType; // тип недвижимости
  wallMaterial: TPropertyWallMaterial; // материал стен
  usage: TPropertyUsageType; // виды использования
  thirdLiability: boolean; // Ответственность перед третьими лицами (соседи)
}

export interface IPropertyInsurance {
  propertyInsuranceId: string;
  individualId: string;
  address: IAddress | null;
  cost: number;
  creationDate: string;
  startDate: string;
  endDate: string;
  insuranceStatus: TInsuranceStatus;
  parentInsuranceId: string;
  rejectionReport: null | string;
  rejectionDate: null | string;
  sumInsured: number;
  paymentFrequency: TPaymentFrequency;
  paymentSum: number;
  companyId: null | string;
  propertyId: IProperty | null;
  risksTheft: boolean;
  risksFire: boolean;
  risksFlooding: boolean;
  risksDisasters: boolean;
  documents: string;
}

export interface IPropertyClaim {
  claimId: string;
  propertyTypeDescription: string;
  address: IAddress;
  claimAmount: number;
  propertyInsuranceId: string;
  dateOfIncident: string;
  dateOfClaim: string;
  claimStatus: string;
  reasonForRejection: string;
}

export interface IPropertyAgreement {
  propertyAgreementId: string;
  agreementNumber: string;
  date: string;
  paymentStatus: TPaymentStatus;
  active: boolean;
}

export type TPropertyInstance = IPropertyClaim | IPropertyInsurance | IPropertyAgreement;
