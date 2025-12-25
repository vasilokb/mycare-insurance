import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { IEmployee, TUserEntity, TUserRole } from './types';

export interface IUserSliceState {
  authUser: TUserEntity;
  userRole: TUserRole;
  employees: IEmployee[];
}

const initialState: IUserSliceState = {
  authUser: null,
  userRole: 'ROLE_USER',
  employees: [],
};

export const userSlice = createSlice({
  name: 'userSlice',
  initialState,
  reducers: {
    setUser(state, action: PayloadAction<Partial<TUserEntity>>) {
      // если юзер есть, то прокидывает его и то, что нужно обновить
      state.authUser = action.payload
        ? ({ ...(state.authUser ?? {}), ...action.payload } as TUserEntity)
        : null;
    },
    updateRole(state, action: PayloadAction<TUserRole>) {
      state.userRole = action.payload;
    },

    setUsersEmployee: (state, action: PayloadAction<IEmployee[]>) => {
      state.employees = [...action.payload];
    },
  },
});

export const { setUser, updateRole } = userSlice.actions;
