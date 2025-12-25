import { createSlice } from '@reduxjs/toolkit';
import { IAutoPolicy } from './types';

interface IState {
  insurancePayments: IAutoPolicy[];
}

const initialState: IState = {
  insurancePayments: [],
};

export const autoSlice = createSlice({
  name: 'autoSlice',
  initialState,
  reducers: {},
});
