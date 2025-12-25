import { createSlice } from '@reduxjs/toolkit';

import { IDmsAgreement, IDmsClaim, TDmsInsurance } from './types';

import { addCrudReducers } from '../../utils/addCrudReducers';

export interface IDmsSliceState {
  claims: IDmsClaim[];
  agreements: IDmsAgreement[];
  insurances: TDmsInsurance[];
}

const initialState: IDmsSliceState = {
  claims: [],
  agreements: [],
  insurances: [],
};

const agreementActions = addCrudReducers<IDmsSliceState, IDmsAgreement, 'DmsAgreements'>(
  'DmsAgreements',
  'agreements',
  'dms_agreement_id'
);
const insurancesActions = addCrudReducers<IDmsSliceState, TDmsInsurance, 'DmsInsurances'>(
  'DmsInsurances',
  'insurances',
  'dms_insurance_id'
);
const claimsActions = addCrudReducers<IDmsSliceState, IDmsClaim, 'DmsClaims'>(
  'DmsClaims',
  'claims',
  'dms_payment_id'
);

export const dmsSlice = createSlice({
  name: 'dmsSlice',
  initialState,
  reducers: {
    ...agreementActions,
    ...insurancesActions,
    ...claimsActions,
  },
});

export const dmsActions = dmsSlice.actions;
