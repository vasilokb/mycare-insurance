import { createSlice } from '@reduxjs/toolkit';
import { IPropertyInsurance, IPropertyClaim, IPropertyAgreement } from './types';

import { addCrudReducers } from '../../utils/addCrudReducers';

export interface IPropertySliceState {
  agreements: IPropertyAgreement[];
  insurances: IPropertyInsurance[];
  claims: IPropertyClaim[];
}

const initialState: IPropertySliceState = {
  agreements: [],
  insurances: [],
  claims: [],
};

const agreementActions = addCrudReducers<
  IPropertySliceState,
  IPropertyAgreement,
  'PropertyAgreements'
>('PropertyAgreements', 'agreements', 'propertyAgreementId');
const insurancesActions = addCrudReducers<
  IPropertySliceState,
  IPropertyInsurance,
  'PropertyInsurances'
>('PropertyInsurances', 'insurances', 'propertyInsuranceId');
const claimsActions = addCrudReducers<IPropertySliceState, IPropertyClaim, 'PropertyClaims'>(
  'PropertyClaims',
  'claims',
  'claimId'
);

export const propertySlice = createSlice({
  name: 'propertySlice',
  initialState,
  reducers: {
    ...agreementActions,
    ...insurancesActions,
    ...claimsActions,
  },
});

export const {
  setPropertyAgreements,
  setPropertyInsurances,
  setPropertyClaims,
  createPropertyAgreements,
  createPropertyClaims,
  createPropertyInsurances,
  deletePropertyAgreements,
  deletePropertyClaims,
  deletePropertyInsurances,
  updatePropertyAgreements,
  updatePropertyClaims,
  updatePropertyInsurances,
} = propertySlice.actions;
export const propertyActions = propertySlice.actions;
