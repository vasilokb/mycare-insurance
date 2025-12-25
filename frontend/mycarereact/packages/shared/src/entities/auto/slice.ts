import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { addCrudReducers } from '../../utils/addCrudReducers';
import {
  IAutoClaim,
  IAutoPaymentRequest,
  IAutoPolicies,
  IAutoPolicy,
  TFullAutoAgreement,
  TFullAutoInsurance,
} from './types';

export interface IAutoSliceState {
  policy: IAutoPolicies[];
  policies: IAutoPolicy[];
  payments: IAutoPaymentRequest[];
  agreements: TFullAutoAgreement[];
  insurances: TFullAutoInsurance[];
}

const initialState: IAutoSliceState = {
  policy: [],
  agreements: [],
  insurances: [],
  policies: [],
  payments: [],
};

const agreementActions = addCrudReducers<IAutoSliceState, TFullAutoAgreement, 'AutoAgreements'>(
  'AutoAgreements',
  'agreements',
  'agreement_number'
);
const insurancesActions = addCrudReducers<IAutoSliceState, TFullAutoInsurance, 'AutoInsurances'>(
  'AutoInsurances',
  'insurances',
  'autoInsuranceId'
);
const claimsActions = addCrudReducers<IAutoSliceState, IAutoClaim, 'AutoClaims'>(
  'AutoClaims',
  'policy',
  'id'
);

const autoSlice = createSlice({
  name: 'autoSlice',
  initialState,
  reducers: {
    setAutoPolicies(state, action: PayloadAction<IAutoPolicy[]>) {
      state.policies = [...action.payload];
    },
    setAutoPayments(state, action: PayloadAction<IAutoPaymentRequest[]>) {
      state.payments = [...action.payload];
    },
    setAutoPolicy(state, action: PayloadAction<IAutoPolicies[]>) {
      state.policy = [...action.payload];
    },
    ...agreementActions,
    ...claimsActions,
    ...insurancesActions,
  },
});

export const autoSliceReducer = autoSlice.reducer;
export const autoActions = autoSlice.actions;
