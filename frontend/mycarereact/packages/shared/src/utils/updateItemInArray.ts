import { PayloadAction } from '@reduxjs/toolkit';
import { ICrudDto } from '../types';

export function updateItemInArray<T>(fieldBy: keyof T, value: Partial<T>, array: T[]) {
  return [...array].map((item) =>
    item[fieldBy] === value[fieldBy] ? { ...item, ...value } : item
  );
}

export function createUpdateReducer<TState, T>({ key, name }: ICrudDto<TState, T>) {
  return (state: TState, action: PayloadAction<Partial<T>>) => {
    state[name] = updateItemInArray<Partial<T>>(
      key,
      action.payload,
      state[name] as T[]
    ) as TState[keyof TState];
  };
}
