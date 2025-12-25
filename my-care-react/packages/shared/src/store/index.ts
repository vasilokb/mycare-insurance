import { configureStore } from '@reduxjs/toolkit';

import { authSlice, authApiSlice } from '../entities/auth';
import { autoSlice, autoApi } from '../entities/auto';
import { dmsSlice, dmsApi } from '../entities/dms';
import { newsApi } from '../entities/info';
import { propertySlice, propertyApi } from '../entities/property';
import { riskApi, riskSlice } from '../entities/risks';
import { travelSlice, travelApi } from '../entities/travel';
import { userSlice } from '../entities/user';

// ошибка безвредная
export const store = configureStore({
  reducer: {
    // ASYNC
    [authApiSlice.reducerPath]: authApiSlice.reducer,
    [autoApi.reducerPath]: autoApi.reducer,
    [dmsApi.reducerPath]: dmsApi.reducer,
    [newsApi.reducerPath]: newsApi.reducer,
    [propertyApi.reducerPath]: propertyApi.reducer,
    [riskApi.reducerPath]: riskApi.reducer,
    [travelApi.reducerPath]: travelApi.reducer,
    // [userApi.reducerPath]: userApi.reducer,

    // COMMON
    auth: authSlice.reducer,
    auto: autoSlice.reducer,
    dms: dmsSlice.reducer,
    property: propertySlice.reducer,
    risks: riskSlice.reducer,
    travel: travelSlice.reducer,
    user: userSlice.reducer,
  },
});
