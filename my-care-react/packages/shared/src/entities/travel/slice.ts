import { createSlice, PayloadAction, Draft } from '@reduxjs/toolkit';

import { ITravelInsurance, TTravelInstance, ITravelAgreement, ITravelClaim } from './types';

import { ICrudDto } from '../../types';
import { updateItemInArray } from '../../utils';

interface IState {
  agreements: ITravelAgreement[];
  insurances: ITravelInsurance[];
  claims: ITravelClaim[];
}

const initialState: IState = {
  agreements: [],
  insurances: [],
  claims: [],
};

export const travelSlice = createSlice({
  name: 'travelSlice',
  initialState,
  reducers: {
    setTravelAgreements(state, action: PayloadAction<ITravelAgreement[]>) {
      state.agreements = [...action.payload];
    },
    setTravelInsurances(state, action: PayloadAction<ITravelInsurance[]>) {
      state.insurances = [...action.payload];
    },
    setTravelClaims(state, action: PayloadAction<ITravelClaim[]>) {
      state.claims = [...action.payload];
    },

    updateTravel: (state, action: PayloadAction<ICrudDto<IState, TTravelInstance>>) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<ITravelAgreement>[] & Draft<ITravelInsurance>[] & Draft<ITravelClaim>[];

      state[action.payload.name] = updatedArray;
    },
  },
});

export const { updateTravel, setTravelAgreements, setTravelInsurances, setTravelClaims } =
  travelSlice.actions;
