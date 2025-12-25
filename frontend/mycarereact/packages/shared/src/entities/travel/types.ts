import { TInsuranceStatus, TPaymentStatus } from '../../types';

export type TTravelProgramType = 'BASIC' | 'CLASSIC' | 'MAXIMUM';
export type TTravelInstalment = 'ONE' | 'THREE' | 'SIX';
export type TTravelCountry = 'EUR' | 'AS' | 'AFR' | 'AM';
export type TTravelSport =
  | 'NONE'
  | 'CLIMBING'
  | 'BASKETBALL'
  | 'WAKEBOARDING'
  | 'WATER_POLO'
  | 'VOLLEYBALL'
  | 'CYCLING'
  | 'SKIING'
  | 'KITING'
  | 'SURFING'
  | 'SNOWBOARDING'
  | 'TREKKING'
  | 'OTHER';

export type TAviationAirCraftType = 'SLA' | 'LA' | 'OTHER';
export type TFlightPurpose = 'AON' | 'AWORK' | 'COMMERC' | 'TRAIN';

export interface ITravelProgram {
  travelProgramId: string;
  birthdate: string;
  country: TTravelCountry;
  sport: TTravelSport;
  travelProgramType: TTravelProgramType;
  medicalCost: boolean;
  medicalTransportation: boolean;
  deathRepatriation: boolean;
  emergStomatology: boolean;
  transportCost: boolean;
  urgentMessages: boolean;
  lostDocuments: boolean;
  legalSupport: boolean;
  baggage: boolean;
  thirdLiability: boolean;
  observation: boolean;
  optionsPack: {
    optionsPackId: string;
    cancellation: boolean;
    accident: boolean;
    personalItem: boolean;
    apartment: boolean;
    pregnancyComplication: boolean;
  };
}

export interface IAvationProgram {
  aviationProgramId: string;
  aircraftType: TAviationAirCraftType;
  flightPurpose: TFlightPurpose;
  amountCivilLiability: number;
  pilotQualification: boolean;
  aircraft: {
    aircraftId: string;
    operatorName: string;
    registrationNumber: string;
    certificateNumber: string;
    certificateValidity: string;
  };
  peopleOnBoard: {
    peopleOnBoardId: string;
    crewCount: number;
    amountOneCrew: number;
    passengersCount: number;
    amountOnePass: number;
    personalItems: boolean;
    medicalExpenses: boolean;
  };
}

export interface ITravelInsurance {
  travelInsuranceId: string; // id
  creationDate: string; // дата создания
  insuranceStatus: TInsuranceStatus; // статус заявки
  rejectionReport: null | string; // причина отказа
  startDate: string; // дата начала
  endDate: string; // дата окончания
  isDeleted: null | boolean; // удалена ли
  sumInsured: number; // Страховая сумма
  cost: number; // Стоимость полиса
  instalment: TTravelInstalment; // рассрочка  (на 1, 3 или 6 месяцев)
  travelProgram: ITravelProgram | null; // id
  aviationProgram: IAvationProgram | null; // id
}

// export interface ITravelAgreement {
//   travelAgreementId: string;
//   travelInsuranceId: string;
//   date: string;
//   isActive: boolean;
//   paymentStatus: TPaymentStatus;
//   agreementNumber: number;
// }

export interface ITravelPolicy {
  travelAgreementId: string;
  travelInsuranceId: string;
  date: string;
  isActive: boolean;
  paymentStatus: TPaymentStatus;
  agreementNumber: string;
  startDate: string;
  endDate: string;
  travelProgramType: TTravelProgramType;
}

export interface ITravelClaim {
  travelClaimId: string;
  travel_agreement_id: string;
  claimAmount: number;
  desciptionOfDamage: string;
  dateOfIncident: string;
  dateOfClaim: string;
  claimStatus: string;
  reasonForRejection: TInsuranceStatus;
}

export type TTravelInstance = ITravelInsurance | ITravelPolicy | ITravelClaim;
