import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { propertyApiUrl } from './const';
import { IPropertyPaymentRequest, IPropertyPolicy } from './types';

export const propertyApi = createApi({
  reducerPath: 'propertyApi',
  baseQuery: fetchBaseQuery({ baseUrl: propertyApiUrl }),
  endpoints: (builder) => ({
    getPropertyPolicyByUserId: builder.query<IPropertyPolicy[], string>({
      query: (id) => `property-insurance/agreements?individualId=${id}`,
    }),
    getPropertyPaymentsByUserId: builder.query<IPropertyPaymentRequest[], string>({
      query: (id) => `claims/view/${id}`,
    }),
    getPropertyClaimsByUserId: builder.query<IPropertyPolicy[], string>({
      query: (id) => `property-insurance/agreements?individualId=${id}`,
    }),
  }),
});

export const {
  useGetPropertyPaymentsByUserIdQuery,
  useGetPropertyClaimsByUserIdQuery,
  useGetPropertyPolicyByUserIdQuery,
} = propertyApi;
