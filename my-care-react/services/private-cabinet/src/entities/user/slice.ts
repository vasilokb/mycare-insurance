import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { IIndividual, TUser, TUserEntity } from './types';

interface IState {
  user: TUserEntity;
}

const initialState: IState = {
  user: {
    user_role: 'USER',
    user_type: 'individual',
    user_id: {
      birth_date: new Date().toDateString(),
      first_name: 'Тестер',
      last_name: 'Тесторовский',
      middle_name: 'Тестерович',
      gender: 'MALE',
      passport_department: 'Отдел',
      passport_issue_date: new Date().toDateString(),
      passport_number: 'Номер паспорта',
      passport_series: 'Серия',
      passport_validity_date: new Date().toDateString(),
      user_id: '10111681-d18f-4830-ac25-c1f3460d6311',
    } as IIndividual,
    address_post: 'ул. Тестовая, дом 666',
    address_reg: 'ул. Тестовая, дом 666',
    create_date: new Date().toDateString(),
    email: 'test@test.com',
    is_active: true,
    login: 'email',
    password_hash: '',
    phone: '+7123456789',
    update_date: new Date().toDateString(),
  } as TUser,
};

export const userSlice = createSlice({
  name: 'userSlice',
  initialState,
  reducers: {
    setUser(state, action: PayloadAction<Partial<TUserEntity>>) {
      // если юзер есть, то прокидывает его и то, что нужно обновить
      state.user =
        action.payload && state.user ? ({ ...state.user, ...action.payload } as TUserEntity) : null;
    },
  },
});

export const { setUser } = userSlice.actions;
