import { IAddress, TInsuranceStatus, TPaymentFrequency } from 'shared/types';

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

export interface IPropertyPolicy {
  propertyInsuranceId: string;
  individualId: string;
  address: IAddress | null;
  cost: number;
  creationDate: string;
  startDate: string;
  endDate: string;
  // TODO посмотреть еще варианты + отдельный тип
  insuranceStatus: TInsuranceStatus;
  parentInsuranceId: string;
  rejectionReport: null | string;
  rejectionDate: null | string;
  sumInsured: number;
  // TODO посмотреть еще варианты + отдельный тип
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

export interface IPropertyPaymentRequest {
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
