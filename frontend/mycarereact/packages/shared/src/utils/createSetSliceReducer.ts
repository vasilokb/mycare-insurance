// createSetSliceReducer.ts
import { PayloadAction } from '@reduxjs/toolkit';

type TItem<S> = S[keyof S] extends Array<infer U> ? U : never;

export const createSliceReducer = <TState, T extends TItem<TState>>(key: keyof TState) => {
  return (state: TState, action: PayloadAction<T[]>) => {
    state[key] = [...action.payload] as TState[keyof TState];
  };
};

export const createSetSliceReducer = <TState>() => {
  return <T extends TItem<TState>>(key: keyof TState) => {
    return createSliceReducer<TState, T>(key);
  };
};
