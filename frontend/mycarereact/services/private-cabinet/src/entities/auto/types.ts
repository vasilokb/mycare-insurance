import { TInsuranceStatus, TPaymentFrequency, TPaymentStatus } from 'shared/types';

export type TAutoCategory = 'CAR' | 'CARGO' | 'BUS' | 'TRAILER' | 'MOTORBIKE';
export type TAutoInsuranceType = 'OSAGO' | 'CASCO' | 'GREEN' | 'BLUE';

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

export interface IAutoPaymentRequest {
  claimAmount: number;
  autoAgreementNumber: string;
  dataOfAccident: string;
  dataOfClaim: string;
  claimStatus: string;
  reasonForRejection: string;
  descriptionOfDamage: string;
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
