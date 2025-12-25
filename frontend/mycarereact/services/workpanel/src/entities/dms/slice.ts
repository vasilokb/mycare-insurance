import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { IDmsPolicy } from './types';

interface IState {
  policies: IDmsPolicy[];
}

const initialState: IState = {
  policies: [],
};

export const dmsSlice = createSlice({
  name: 'dmsSlice',
  initialState,
  reducers: {
    setDmsPolicies(state, action: PayloadAction<IDmsPolicy[]>) {
      state.policies = [...action.payload];
    },
  },
});

export const { setDmsPolicies } = dmsSlice.actions;
