import { createSlice, Draft, PayloadAction } from '@reduxjs/toolkit';
import { IPropertyInsurance, IPropertyClaim, TPropertyInstance, IPropertyAgreement } from './types';

import { ICrudDto } from '../../types';
import { updateItemInArray } from '../../utils';

interface IState {
  agreements: IPropertyAgreement[];
  insurances: IPropertyInsurance[];
  claims: IPropertyClaim[];
}

const initialState: IState = {
  agreements: [],
  insurances: [],
  claims: [],
};

export const propertySlice = createSlice({
  name: 'propertySlice',
  initialState,
  reducers: {
    setPropertyAgreements(state, action: PayloadAction<IPropertyAgreement[]>) {
      state.agreements = [...action.payload];
    },
    setPropertyInsurances(state, action: PayloadAction<IPropertyInsurance[]>) {
      state.insurances = [...action.payload];
    },
    setPropertyClaims(state, action: PayloadAction<IPropertyClaim[]>) {
      state.claims = [...action.payload];
    },

    updateProperty: (state, action: PayloadAction<ICrudDto<IState, TPropertyInstance>>) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<IPropertyClaim>[] & Draft<IPropertyAgreement>[] & Draft<IPropertyInsurance>[];

      state[action.payload.name] = updatedArray;
    },
  },
});

export const { updateProperty, setPropertyAgreements, setPropertyInsurances, setPropertyClaims } =
  propertySlice.actions;
