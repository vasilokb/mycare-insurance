import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { ITravelInsurance } from './types';

interface IState {
  // policies: IPropertyPolicy[];
  // payments: IPropertyPaymentRequest[];
  claims: ITravelInsurance[];
}

const initialState: IState = {
  // policies: [],
  // payments: [],
  claims: [],
};

export const travelSlice = createSlice({
  name: 'travelSlice',
  initialState,
  reducers: {
    // setPropertyPolicies(state, action: PayloadAction<IPropertyPolicy[]>) {
    //   state.policies = [...action.payload];
    // },
    // setPropertyPayments(state, action: PayloadAction<IPropertyPaymentRequest[]>) {
    //   state.payments = [...action.payload];
    // },
    setTravelClaims(state, action: PayloadAction<ITravelInsurance[]>) {
      state.claims = [...action.payload];
    },
  },
});

export const { setTravelClaims } = travelSlice.actions;
