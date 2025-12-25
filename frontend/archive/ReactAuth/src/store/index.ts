import { configureStore } from '@reduxjs/toolkit';
import authReducer from './authSlice';
import { authApiSlice } from 'api/authSlice';
import { codeApiSlice } from 'api/codeApiSlice';
import { userApiSlice } from 'api/userApiSlice';

export const store = configureStore({
  reducer: {
    auth: authReducer,
    [authApiSlice.reducerPath]: authApiSlice.reducer,
    [codeApiSlice.reducerPath]: codeApiSlice.reducer,
    [userApiSlice.reducerPath]: userApiSlice.reducer,
  },
  middleware: (getDefaultMiddleware) =>
    getDefaultMiddleware()
      .concat(authApiSlice.middleware)
      .concat(codeApiSlice.middleware)
      .concat(userApiSlice.middleware),
});

export type State = ReturnType<typeof store.getState>;
