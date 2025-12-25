import { useDispatch, useSelector } from 'react-redux';

import { store } from '../store';

export interface IAddress {
  addressId: string;
  country: string;
  region: string;
  district: string;
  city: string;
  street: string;
  houseNumber: number;
  buildNumber: number;
  apartmentNumber: number;
}

export type TStore = typeof store;
export type TStoreState = ReturnType<typeof store.getState>;
export const useTypedDispatch = useDispatch.withTypes<typeof store.dispatch>();
export const useTypedSelector = useSelector.withTypes<ReturnType<typeof store.getState>>();

export type TInsuranceStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';
export type TPaymentFrequency =
  | 'ONCE_IN_MONTH'
  | 'ONCE_IN_THREE_MONTHS'
  | 'ONCE_IN_SIX_MONTHS'
  | 'ONCE_IN_TWELVE_MONTHS';

export type TPaymentStatus = 'PAID' | 'FAILED' | 'PENDING';
export type TProgramType = 'BASIC' | 'CLASSIC' | 'MAXIMUM';

export interface ICrudDto<S, I> {
  name: keyof S;
  key: keyof I;
}

export type TOfficeHoursParams = {
  weekday: {
    startTime: string;
    endTime: string;
    lunchStartTime: string;
    lunchEndTime: string;
  };
  weekend: {
    startTime: string;
    endTime: string;
    lunchStartTime: string;
    lunchEndTime: string;
  };
};

export interface IError {
  status: number;
  message: string;
}

export interface IFullError {
  data: IError;
  status: number;
}
