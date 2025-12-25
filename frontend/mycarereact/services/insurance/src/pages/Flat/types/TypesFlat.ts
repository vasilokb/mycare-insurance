import z from 'zod';
import { FlatScheme } from '../validator/FlatShema';
export type FlatFormType = z.infer<typeof FlatScheme>;

export type TFlatInsuranceResponse = {
  propertyInsuranceId?: string;
  message?: string;
};

export type TFlatInsuranceRequest = {
  individualId: string;
  address: {
    country: string;
    region: string;
    district: string;
    city: string;
    street: string;
    houseNumber: string;
    buildNumber: string;
    apartmentNumber: string;
  };
  apartmentParameters: {
    square: number;
    costOfProperty: number;
    costOfFinishing: number;
    yearBuild: number;
    usage: string;
    thirdLiability: boolean;
    wallMaterial: string;
    propertyType: string;
  };
  propertyInsurance: {
    cost: number;
    startDate: string;
    endDate: string;
    sumInsured: number;
    paymentSum: number;
    insuranceStatus: string;
    paymentFrequency: string;
    risksTheft: boolean;
    risksFire: boolean;
    risksFlooding: boolean;
    risksDisasters: boolean;
    documents: string;
  };
};

export type Props = {
  handleBackward: () => void;
  handleClick?: () => void;
};

export type TUseObject = {
  value: string;
  label: string;
};
