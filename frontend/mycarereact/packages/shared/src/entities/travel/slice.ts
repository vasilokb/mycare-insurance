import { createSlice, PayloadAction } from '@reduxjs/toolkit';

import { ITravelClaim, ITravelInsurance, ITravelPolicy } from './types';

import { addCrudReducers } from '../../utils/addCrudReducers';

export interface ITravelSliceState {
  // agreements: ITravelAgreement[];
  insurances: ITravelInsurance[];
  claims: ITravelClaim[];
  policies: ITravelPolicy[];
}

const initialState: ITravelSliceState = {
  // agreements: [],
  insurances: [],
  claims: [],
  policies: [],
};

// const agreementActions = addCrudReducers<ITravelSliceState, ITravelAgreement, 'TravelAgreements'>(
//   'TravelAgreements',
//   'agreements',
//   'travelAgreementId'
// );
const insurancesActions = addCrudReducers<ITravelSliceState, ITravelInsurance, 'TravelInsurances'>(
  'TravelInsurances',
  'insurances',
  'travelInsuranceId'
);
const claimsActions = addCrudReducers<ITravelSliceState, ITravelClaim, 'TravelClaims'>(
  'TravelClaims',
  'claims',
  'travelClaimId'
);

export const travelSlice = createSlice({
  name: 'travelSlice',
  initialState,
  reducers: {
    setTravelPolicies(state, action: PayloadAction<ITravelPolicy[]>) {
      state.policies = [...action.payload];
    },
    // ...agreementActions,
    ...insurancesActions,
    ...claimsActions,
  },
});

export const travelActions = travelSlice.actions;
