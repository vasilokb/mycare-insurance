export interface IFormInsurance {
  insuranceCity?: string;
  typeRisk?: {
    water: boolean;
    fire: boolean;
  };
  typeOffice: string;
  insuranceSquare: string;
  moveAbleTransport: {
    insuranceSumMoveable: string;
    moveAble: boolean;
  };
  addressId: string;
  cost: number;
  is_deleted: boolean;
  insurancePeriod: {
    insuranceStartDate: string;
    insuranceEndDate: string;
  };
  insurance_status: string;
  sum_insured: number;
  paymentFrequency: string;
  payment_sum: number;
  company_id: string;
  property_type_id: string;
  property_id: string;
}

export interface IRequestBody {
  commercial_type: string;
  square: string;
  is_chattel: boolean;
  cost_chattel: string;
  addressId: string;
  cost: number;
  is_deleted: boolean;
  start_date: string;
  end_date: string;
  insurance_status: string;
  sum_insured: number;
  payment_frequency: string;
  payment_sum: number;
  company_id: string;
  property_type_id: string;
  property_id: string;
}
