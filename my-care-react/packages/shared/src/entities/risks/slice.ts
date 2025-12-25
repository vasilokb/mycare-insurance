import { createSlice, Draft, PayloadAction } from '@reduxjs/toolkit';
import { IRiskAgreement, IRiskClaim, IRiskInsurance, TRiskInsurance } from './types';

import { ICrudDto } from '../../types';
import { updateItemInArray } from '../../utils';

interface IState {
  agreements: IRiskAgreement[];
  insurances: IRiskInsurance[];
  claims: IRiskClaim[];
}

const initialState: IState = {
  agreements: [],
  insurances: [],
  claims: [],
};

export const riskSlice = createSlice({
  name: 'riskSlice',
  initialState,
  reducers: {
    setRiskAgreements(state, action: PayloadAction<IRiskAgreement[]>) {
      state.agreements = [...action.payload];
    },
    setRiskInsurances(state, action: PayloadAction<IRiskInsurance[]>) {
      state.insurances = [...action.payload];
    },
    setRiskClaims(state, action: PayloadAction<IRiskClaim[]>) {
      state.claims = [...action.payload];
    },

    updateRisks: (state, action: PayloadAction<ICrudDto<IState, TRiskInsurance>>) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<IRiskClaim>[] & Draft<IRiskAgreement>[] & Draft<IRiskInsurance>[];

      state[action.payload.name] = updatedArray;
    },
  },
});

export const { updateRisks, setRiskAgreements, setRiskInsurances, setRiskClaims } =
  riskSlice.actions;
