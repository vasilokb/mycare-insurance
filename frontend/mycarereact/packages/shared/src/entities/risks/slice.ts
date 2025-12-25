import { createSlice } from '@reduxjs/toolkit';
import { IRiskAgreement, IRiskClaim, IRiskInsurance } from './types';

import { addCrudReducers } from '../../utils/addCrudReducers';

export interface IRiskSliceState {
  agreements: IRiskAgreement[];
  insurances: IRiskInsurance[];
  claims: IRiskClaim[];
}

const initialState: IRiskSliceState = {
  agreements: [],
  insurances: [],
  claims: [],
};

const agreementActions = addCrudReducers<IRiskSliceState, IRiskAgreement, 'RiskAgreements'>(
  'RiskAgreements',
  'agreements',
  'riskAgreementId'
);
const insurancesActions = addCrudReducers<IRiskSliceState, IRiskInsurance, 'RiskInsurances'>(
  'RiskInsurances',
  'insurances',
  'riskInsuranceId'
);
const claimsActions = addCrudReducers<IRiskSliceState, IRiskClaim, 'RiskClaims'>(
  'RiskClaims',
  'claims',
  'claimId'
);

export const riskSlice = createSlice({
  name: 'riskSlice',
  initialState,
  reducers: {
    ...agreementActions,
    ...insurancesActions,
    ...claimsActions,
  },
});

export const riskActions = riskSlice.actions;
