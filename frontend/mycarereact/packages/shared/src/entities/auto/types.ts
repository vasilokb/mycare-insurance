import { TInsuranceStatus, TPaymentFrequency, TPaymentStatus } from '../../types';

export type TAutoCategory = 'CAR' | 'CARGO' | 'BUS' | 'TRAILER' | 'MOTORBIKE';
export type TAutoInsuranceType = 'OSAGO' | 'CASCO' | 'GREEN' | 'BLUE';

export interface IAutoPolicyDocument {
  documentType: 'PHOTOGRAPH';
  documentName: string;
  uploadDate: string;
  documentId: string;
}

export interface IAuto {
  autoId: string; // id
  autoRegNumber: string; // номер
  registered: boolean; // поставлен на учет
  registeredCity: string; // город регистрации
  pts: string; // ПТС
  vin: string; // VIN
  category: TAutoCategory; // категория авто
  brand: string; // марка авто
  model: string; // модель авто
  year: {
    value: number; // Год выпуска автомобиля
    leap: boolean;
  };
  modification: string; // Тип кузова автомобиля
  power: number; // мощность в л/с
}

export interface IAutoProgram {
  autoProgramId: string;
  trafficAccident: boolean;
  autoTheft: boolean;
  vandalism: boolean;
  fire: boolean;
  disaster: boolean;
  fallingObjects: boolean;
  animalCollision: boolean;
  responsibility: boolean;
}

export interface IAutoPolicy {
  autoInsuranceId: string;
  creationDate: string;
  insuranceStatus: TInsuranceStatus;
  rejectionReport: string | null;
  isDeleted: boolean;
  sumInsured: number;
  cost: number;
  insuranceType: TAutoInsuranceType;
  startDate: string;
  endDate: null | string;
  paymentFrequency: TPaymentFrequency;
  paymentSum: number;
  autoProgram: IAutoProgram;
  auto: IAuto | null;
}

export interface IAutoPolicies {
  isActive: boolean;
  paymentStatus: TPaymentStatus;
  agreementNumber: string;
  date: string;
  autoInsuranceDto: {
    autoInsuranceId: string;
  };
}

export interface IAutoPaymentRequest {
  claimAmount: number;
  autoAgreementNumber: string;
  dataOfAccident: string;
  dataOfClaim: string;
  claimStatus: string;
  reasonForRejection: string;
  descriptionOfDamage: string;
}

export interface IAutoClaim {
  id: string;
  claimAmount: number;
  autoAgreementNumber: string;
  dataOfAccident: string;
  dataOfClaim: string;
  claimStatus: TInsuranceStatus;
  reasonForRejection: string;
  descriptionOfDamage: string;
  documents: IAutoPolicyDocument[];
}

export interface IAutoAgreement<I = string> {
  auto_agreement_id: string;
  auto_insurance_id: I;
  is_active: boolean;
  payment_status: TPaymentStatus;
  agreement_number: number;
}

export interface IAutoInsurance<P = string, A = string> {
  autoInsuranceId: string;
  individual_id: string;
  auto_program_id: P;
  auto_id: A;
  creation_date: string;
  insuranceStatus: TInsuranceStatus;
  rejection_report: string | null;
  is_deleted: boolean;
  sum_insured: number;
  cost: number;
  payment_sum: number;
  insurance_type: string;
  startDate: string;
  end_date: string;
  payment_frequency: TPaymentFrequency;
}

export type TFullAutoInsurance = IAutoInsurance<IAutoProgram, IAuto>;
export type TFullAutoAgreement = IAutoAgreement<IAutoInsurance>;

export type TAutoInstance = TFullAutoAgreement | IAutoClaim | TFullAutoInsurance;
