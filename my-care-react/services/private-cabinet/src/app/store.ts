import { configureStore } from '@reduxjs/toolkit';

import { autoApi, autoSlice } from 'entities/auto';
import { propertyApi, propertySlice } from 'entities/property';
import { travelApi, travelSlice } from 'entities/travel';
import { userSlice } from 'entities/user';

const reducers = {
  auto: autoSlice.reducer,
  property: propertySlice.reducer,
  travel: travelSlice.reducer,
  user: userSlice.reducer,

  // async
  [propertyApi.reducerPath]: propertyApi.reducer,
  [travelApi.reducerPath]: travelApi.reducer,
  [autoApi.reducerPath]: autoApi.reducer,
};

const middlewares = [
  // все мидлварины
  propertyApi.middleware,
  autoApi.middleware,
  travelApi.middleware,
];

const store = configureStore({
  reducer: reducers,
  middleware: (getDefaultMiddleware) => getDefaultMiddleware().concat(...middlewares),
});

const privateCabinetStore = { reducers, middlewares };
export { store };
export default privateCabinetStore;
