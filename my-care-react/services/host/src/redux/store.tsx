import { configureStore } from '@reduxjs/toolkit';
import { infoServiceApi } from './service/GetInfoService';
export const store = configureStore({
  reducer: { [infoServiceApi.reducerPath]: infoServiceApi.reducer },

  middleware: (getDefaultMiddleware) => getDefaultMiddleware().concat(infoServiceApi.middleware),
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;
