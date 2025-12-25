import z from 'zod';
import { AviationScheme } from '../validator/AviationSchema';
import { UseControllerProps } from 'react-hook-form';

export type AviationForm = z.infer<typeof AviationScheme>;

export type TAviationInsuranceResponse = {
  travelInsuranceId?: string;
};

export type TAviationInsuranceRequest = {
  travelInsurance: {
    individualId: string;
    insuranceStatus: string;
    startDate: string;
    endDate: string;
    sumInsured: number;
    cost: number;
    instalment: number;
  };
  aviationProgram: {
    aircraftType: string;
    flightPurpose: string;
    amountCivilLiability: number;
    pilotQualification: string;
  };
  aircraft: {
    operatorName: string;
    registrationNumber: number;
    certificateNumber: number;
    certificateValidity: string;
  };
  peopleOnBoard: {
    crewCount: string;
    amountOneCrew: number;
    passengersCount: string;
    amountOnePass: number;
    personalItems: string;
    medicalExpenses: string;
  };
};

export interface IGetPriceAviation {
  aircraftType: number;
  sumInsured: string;
  crewCount: number;
  amountOneCrew: string;
  passengersCount: number;
  amountOnePass: string;
  startDate: Date;
  endDate: Date;
  paymentFrequency: number;
  medicine: boolean;
  personalItems: boolean;
  flightPurpose: string;
}

export type CommonProps = {
  label?: string;
  isDisabled?: boolean;
};

export type TCounterAviationProps = UseControllerProps<AviationForm> & CommonProps;
