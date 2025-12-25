// createSetSliceReducer.ts
import { PayloadAction } from '@reduxjs/toolkit';

type TItem<S> = S[keyof S] extends Array<infer U> ? U : never;

export const createDeleteSliceReducer = <TState, T extends TItem<TState>>(
  key: keyof TState,
  fieldBy: keyof T
) => {
  return (state: TState, action: PayloadAction<string>) => {
    state[key] = [...(state[key] as unknown[])].filter(
      (item: T) => item[fieldBy] !== action.payload
    ) as TState[keyof TState];
  };
};
