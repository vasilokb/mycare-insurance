import { createSlice, Draft, PayloadAction } from "@reduxjs/toolkit";
import {
  TFullAutoAgreement,
  TFullAutoInsurance,
  IAutoClaim,
  TAutoInstance,
} from "./types";
import { updateItemInArray } from "../../utils";
import { ICrudDto } from "../../types";

interface IState {
  claims: IAutoClaim[];
  agreements: TFullAutoAgreement[];
  insurances: TFullAutoInsurance[];
}

const initialState: IState = {
  claims: [],
  agreements: [],
  insurances: [],
};

export const autoSlice = createSlice({
  name: "dmsSlice",
  initialState,
  reducers: {
    setAutoClaims: (state, action: PayloadAction<Partial<IAutoClaim[]>>) => {
      state.claims = [...action.payload];
    },
    setAutoInsurances: (
      state,
      action: PayloadAction<Partial<TFullAutoInsurance[]>>
    ) => {
      state.insurances = [...action.payload];
    },
    setAutoAgreements: (
      state,
      action: PayloadAction<Partial<TFullAutoAgreement[]>>
    ) => {
      state.agreements = [...action.payload];
    },
    updateAuto: (
      state,
      action: PayloadAction<ICrudDto<IState, TAutoInstance>>
    ) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<IAutoClaim>[] &
        Draft<TFullAutoAgreement>[] &
        Draft<TFullAutoInsurance>[];

      state[action.payload.name] = updatedArray;
    },
  },
});
