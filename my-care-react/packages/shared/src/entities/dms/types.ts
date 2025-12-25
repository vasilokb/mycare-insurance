import {
  TInsuranceStatus,
  TPaymentFrequency,
  TPaymentStatus,
} from "../../types";

export interface IDmsProgram {
  dms_program_id: string;
  dms_type: string;
  clinic_service: boolean;
  hospitalization: boolean;
  stomatology: boolean;
  ambulance: boolean;
  calling_doctor: boolean;
}

export interface IDmsInsurance<P = string> {
  dms_insurance_id: string;
  individual_id: string;
  dms_program_id: P;
  address_id: string;
  insurance_status: TInsuranceStatus;
  creation_date: string;
  start_date: string;
  end_date: string;
  is_deleted: boolean;
  payment_frequency: TPaymentFrequency;
  cost: number;
  payment_sum: number;
  rejection_report: string | null;
}

export interface IDmsAgreement {
  dms_agreement_id: string;
  dms_insurance_id: string;
  creation_date: string;
  is_active: boolean;
  payment_status: TPaymentStatus;
  dms_agreement_number: number;
}

export interface IDmsClaim {
  dms_payment_id: string;
  dms_agreement_id: string;
  company_id: string;
  status: TInsuranceStatus;
  payment_method: string;
  attachments: string;
  creation_date: string;
}
export type TDmsInsurance = IDmsInsurance<IDmsProgram>;
export type TDmsInstance = IDmsAgreement | IDmsClaim | TDmsInsurance;
