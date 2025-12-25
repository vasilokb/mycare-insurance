import { createSlice, Draft, PayloadAction } from "@reduxjs/toolkit";

import { IDmsAgreement, IDmsClaim, TDmsInsurance, TDmsInstance } from "./types";

import { updateItemInArray } from "../../utils";
import { ICrudDto } from "../../types";

interface IState {
  claims: IDmsClaim[];
  agreements: IDmsAgreement[];
  insurances: TDmsInsurance[];
}

const initialState: IState = {
  claims: [],
  agreements: [],
  insurances: [],
};

export const dmsSlice = createSlice({
  name: "dmsSlice",
  initialState,
  reducers: {
    setDmsClaims: (state, action: PayloadAction<Partial<IDmsClaim[]>>) => {
      state.claims = [...action.payload];
    },
    setDmsInsurances: (
      state,
      action: PayloadAction<Partial<TDmsInsurance[]>>
    ) => {
      state.insurances = [...action.payload];
    },
    setDmsAgreements: (
      state,
      action: PayloadAction<Partial<IDmsAgreement[]>>
    ) => {
      state.agreements = [...action.payload];
    },
    updateDms: (
      state,
      action: PayloadAction<ICrudDto<IState, TDmsInstance>>
    ) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<IDmsClaim>[] & Draft<IDmsAgreement>[] & Draft<TDmsInsurance>[];

      state[action.payload.name] = updatedArray;
    },
  },
});
