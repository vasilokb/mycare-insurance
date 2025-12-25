import {
  TInsuranceStatus,
  TPaymentFrequency,
  TPaymentStatus,
} from "../../types";

export interface IAutoPolicyDocument {
  documentType: "PHOTOGRAPH";
  documentName: string;
  uploadDate: string;
  documentId: string;
}

export interface IAuto {
  auto_id: string;
  auto_reg_number: string;
  registered: boolean;
  registered_city: string;
  pts: string;
  vin: string;
  category: string;
  brand: string;
  model: string;
  year: string;
  modification: string;
  power: number;
}

export interface IAutoProgram {
  id: string;
  responsibility: boolean;
  traffc_accident: boolean;
  auto_theft: boolean;
  vandalism: boolean;
  fire: boolean;
  disaster: boolean;
  falling_objects: boolean;
  animal_collision: boolean;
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
  auto_insnranre_id: string;
  individual_id: string;
  auto_program_id: P;
  auto_id: A;
  creation_date: string;
  insurance_status: TInsuranceStatus;
  rejection_report: string | null;
  is_deleted: boolean;
  sum_insured: number;
  cost: number;
  payment_sum: number;
  insurance_type: string;
  start_date: string;
  end_date: string;
  payment_frequency: TPaymentFrequency;
}

export type TFullAutoInsurance = IAutoInsurance<IAutoProgram, IAuto>;
export type TFullAutoAgreement = IAutoAgreement<IAutoInsurance>;

export type TAutoInstance =
  | TFullAutoAgreement
  | IAutoClaim
  | TFullAutoInsurance;
