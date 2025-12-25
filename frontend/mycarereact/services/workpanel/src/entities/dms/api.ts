import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { dmsApiUrl } from './const';
import { IDmsPolicy } from './types';

export const dmsApi = createApi({
  reducerPath: 'dmsApi',
  baseQuery: fetchBaseQuery({ baseUrl: dmsApiUrl }),
  endpoints: (builder) => ({
    getDmsPolicyByUserId: builder.query<IDmsPolicy[], string>({
      query: (id) => `insurance/${id}`,
    }),
  }),
});

export const { useGetDmsPolicyByUserIdQuery } = dmsApi;
