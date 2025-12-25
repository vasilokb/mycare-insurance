import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { storage } from 'lib/utils';
import { TAuthType } from 'types/auth.types';
import { TSignUpForm } from 'types/form.types';

interface IState {
  step: number;
  authType: TAuthType;
  signUpInfo: TSignUpForm;
  isAuth: boolean;
}

const signUpInfoStorage = storage<TSignUpForm>('signUpInfo');

const initialState: IState = {
  step: +(localStorage.getItem('step') ?? 0),
  authType: (localStorage.getItem('authType') as TAuthType | null) ?? 'legal',
  signUpInfo: signUpInfoStorage.get() ?? ({} as TSignUpForm),
  isAuth: Boolean(localStorage.getItem('isAuth')),
};

export const authSlice = createSlice({
  name: 'authSlice',
  initialState,
  reducers: {
    nextStep(state, action: PayloadAction<TSignUpForm>) {
      if (
        !(
          (state.authType === 'legal' && state.step === 3) ||
          (state.authType === 'user' && state.step === 2)
        )
      ) {
        const newInfo = { ...state.signUpInfo, ...action.payload };

        signUpInfoStorage.set(newInfo);
        localStorage.setItem('step', state.step + 1 + '');

        state.signUpInfo = newInfo;
        ++state.step;
      }
    },
    prevStep(state) {
      if (state.step > 0) {
        localStorage.setItem('step', '' + (state.step - 1));
        state.step--;
      }
    },
    resetAll(state) {
      localStorage.removeItem('step');
      localStorage.removeItem('authType');
      signUpInfoStorage.delete();

      state.signUpInfo = {};
    },
    setAuthType(state, payload: PayloadAction<string>) {
      if (state.authType !== payload.payload) {
        localStorage.setItem('authType', payload.payload);
        localStorage.setItem('step', '0');
        state.authType = payload.payload as TAuthType;
        state.step = 0;
      }
    },
    setIsAuth(state, payload: PayloadAction<boolean>) {
      if (state.isAuth !== payload.payload) {
        localStorage.setItem('isAuth', String(payload.payload));
        state.isAuth = payload.payload;
      }
    },
  },
});

export default authSlice.reducer;
export const { nextStep, setAuthType, prevStep, resetAll, setIsAuth } = authSlice.actions;
