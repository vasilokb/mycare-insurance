import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { IAutoPaymentRequest, IAutoPolicies, IAutoPolicy } from './types';

interface IState {
  policies: IAutoPolicy[];
  policy: IAutoPolicies[];
  payments: IAutoPaymentRequest[];
  claims: IAutoPolicy[];
}

const initialState: IState = {
  policies: [],
  payments: [],
  policy: [],
  claims: [],
};

export const autoSlice = createSlice({
  name: 'autoSlice',
  initialState,
  reducers: {
    setAutoPolicies(state, action: PayloadAction<IAutoPolicy[]>) {
      state.policies = [...action.payload];
    },
    setAutoPolicy(state, action: PayloadAction<IAutoPolicies[]>) {
      state.policy = [...action.payload];
    },
    setAutoPayments(state, action: PayloadAction<IAutoPaymentRequest[]>) {
      state.payments = [...action.payload];
    },
    setAutoClaims(state, action: PayloadAction<IAutoPolicy[]>) {
      state.claims = [...action.payload];
    },
  },
});

export const { setAutoClaims, setAutoPayments, setAutoPolicies, setAutoPolicy } = autoSlice.actions;
