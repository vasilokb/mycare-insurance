import { TInsuranceStatus, TPaymentFrequency } from 'shared/types';

export type TDmsType = 'BASIC' | 'COMPREHENSIVE' | 'MAXIMUM';

export interface IDmsProgram {
  dmsProgramId: '3fa85f64-5717-4562-b3fc-2c963f66afa6';
  dmsType: TDmsType;
  clinicService: boolean;
  hospitalization: boolean;
  stomatology: boolean;
  ambulance: boolean;
  callingDoctor: boolean;
}

export interface IDmsPolicy {
  dmsInsuranceId: string;
  addressId: string;
  creationDate: string;
  startDate: string;
  endDate: string;
  is_deleted: boolean;
  cost: number;
  payment_sum: number;
  rejectionReport: string | null;
  insuranceStatus: TInsuranceStatus;
  paymentFrequency: TPaymentFrequency;
  dmsProgram: IDmsProgram;
}

export interface IDmsPaymentRequest {
  claimAmount: number;
  DmsAgreementNumber: string;
  dataOfAccident: string;
  dataOfClaim: string;
  claimStatus: string;
  reasonForRejection: string;
  descriptionOfDamage: string;
}
