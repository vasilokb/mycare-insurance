import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { IPropertyPolicy, IPropertyPaymentRequest } from './types';

interface IState {
  policies: IPropertyPolicy[];
  payments: IPropertyPaymentRequest[];
  claims: IPropertyPolicy[];
}

const initialState: IState = {
  policies: [],
  payments: [],
  claims: [],
};

export const propertySlice = createSlice({
  name: 'propertySlice',
  initialState,
  reducers: {
    setPropertyPolicies(state, action: PayloadAction<IPropertyPolicy[]>) {
      state.policies = [...action.payload];
    },
    setPropertyPayments(state, action: PayloadAction<IPropertyPaymentRequest[]>) {
      state.payments = [...action.payload];
    },
    setPropertyClaims(state, action: PayloadAction<IPropertyPolicy[]>) {
      state.claims = [...action.payload];
    },
  },
});

export const { setPropertyPolicies, setPropertyPayments, setPropertyClaims } =
  propertySlice.actions;
