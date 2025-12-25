import { PayloadAction } from '@reduxjs/toolkit';
import { createSliceReducer } from './createSetSliceReducer';
import { createUpdateReducer } from './updateItemInArray';
import { createDeleteSliceReducer } from './createDeleteSliceReducer';

type ItemReducers<T extends string, S, P> = {
  [K in `create${T}` | `update${T}`]: (state: S, action: PayloadAction<P>) => void;
};
type ArrayReducers<T extends string, S, P> = {
  [K in `set${T}`]: (state: S, action: PayloadAction<P[]>) => void;
};
type StringReducers<T extends string, S> = {
  [K in `delete${T}`]: (state: S, action: PayloadAction<string>) => void;
};

type TResponse<T extends string, S, P> = ItemReducers<T, S, P> &
  ArrayReducers<T, S, P> &
  StringReducers<T, S>;

export function addCrudReducers<
  State,
  StateItem extends State[keyof State] extends Array<infer U> ? U : never,
  T extends string,
>(rootName: T, name: keyof State, key: keyof StateItem): TResponse<T, State, StateItem> {
  return {
    [`set${rootName}`]: createSliceReducer<State, StateItem>(name),
    [`update${rootName}`]: createUpdateReducer<State, StateItem>({
      key,
      name,
    }),
    [`delete${rootName}`]: createDeleteSliceReducer<State, StateItem>(name, key),
    [`create${rootName}`]: (state: State, action: PayloadAction<StateItem>) => {
      (state[name] as StateItem[]).push(action.payload);
    },
  } as TResponse<T, State, StateItem>;
}
