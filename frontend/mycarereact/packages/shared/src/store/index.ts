import { configureStore } from '@reduxjs/toolkit';

import { authSlice, authApiSlice } from '../entities/auth';
import { autoSliceReducer, autoApi } from '../entities/auto';
import { dmsSlice, dmsApi } from '../entities/dms';
import { infoApi, infoSlice } from '../entities/info';
import { propertySlice, propertyApi } from '../entities/property';
import { riskApi, riskSlice } from '../entities/risks';
import { travelSlice, travelApi } from '../entities/travel';
import { userSlice, userApi } from '../entities/user';
import { TStoreState } from '../types';

const middlewares = [
  authApiSlice.middleware,
  autoApi.middleware,
  dmsApi.middleware,
  infoApi.middleware,
  propertyApi.middleware,
  riskApi.middleware,
  travelApi.middleware,
  userApi.middleware,
];

const asyncReducer = {
  // ASYNC
  [authApiSlice.reducerPath]: authApiSlice.reducer,
  [autoApi.reducerPath]: autoApi.reducer,
  [dmsApi.reducerPath]: dmsApi.reducer,
  [infoApi.reducerPath]: infoApi.reducer,
  [propertyApi.reducerPath]: propertyApi.reducer,
  [riskApi.reducerPath]: riskApi.reducer,
  [travelApi.reducerPath]: travelApi.reducer,
  [userApi.reducerPath]: userApi.reducer,
};

const commonReducer = {
  // COMMON
  auth: authSlice.reducer,
  auto: autoSliceReducer,
  dms: dmsSlice.reducer,
  info: infoSlice.reducer,
  property: propertySlice.reducer,
  risks: riskSlice.reducer,
  travel: travelSlice.reducer,
  user: userSlice.reducer,
};

export const store = configureStore({
  reducer: { ...asyncReducer, ...commonReducer },
  middleware: (getDefaultMiddleware) => getDefaultMiddleware().concat(...middlewares),
});

export const setupStore = (preloadedState?: Partial<TStoreState>) => {
  return configureStore({
    reducer: { ...asyncReducer, ...commonReducer },
    middleware: (getDefaultMiddleware) => getDefaultMiddleware().concat(...middlewares),
    preloadedState,
  });
};
