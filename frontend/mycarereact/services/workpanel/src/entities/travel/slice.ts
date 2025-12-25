import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { ITravelInsurance, ITravelPolicy } from './types';

interface IState {
  policies: ITravelPolicy[];
  // payments: IPropertyPaymentRequest[];
  claims: ITravelInsurance[];
}

const initialState: IState = {
  policies: [],
  // payments: [],
  claims: [],
};

export const travelSlice = createSlice({
  name: 'travelSlice',
  initialState,
  reducers: {
    setTravelPolicies(state, action: PayloadAction<ITravelPolicy[]>) {
      state.policies = [...action.payload];
    },
    // setPropertyPayments(state, action: PayloadAction<IPropertyPaymentRequest[]>) {
    //   state.payments = [...action.payload];
    // },
    setTravelClaims(state, action: PayloadAction<ITravelInsurance[]>) {
      state.claims = [...action.payload];
    },
  },
});

export const { setTravelClaims, setTravelPolicies } = travelSlice.actions;
