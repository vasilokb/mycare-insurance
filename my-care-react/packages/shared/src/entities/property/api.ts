import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { propertyApiUrl } from './const';
import { IPropertyInsurance, IPropertyClaim, TPropertyInstance, IPropertyAgreement } from './types';

const contentType = { 'Content-Type': 'application/json' };

export const propertyApi = createApi({
  reducerPath: 'propertyApi',
  baseQuery: fetchBaseQuery({ baseUrl: propertyApiUrl }),
  endpoints: (builder) => ({
    // ******************* COMMON *******************
    getPropertyByUserId: builder.query<TPropertyInstance[], { path: string; id: string }>({
      query: ({ id, path }) => `${path}?individualId=${id}`,
    }),

    // ******************* INSURANCES *******************
    getPropertyAgreementsByUserId: builder.query<IPropertyAgreement[], string>({
      query: (id) => `property-insurance/agreements?individualId=${id}`,
    }),

    addPropertyInsurance: builder.mutation({
      query: (body) => ({
        url: `property-insurance`,
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    extendPropertyInsurance: builder.mutation({
      query: (body) => ({
        url: `property-insurance/renew`,
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    // ******************* CLAIMS *******************
    getPropertyClaimsByUserId: builder.query<IPropertyClaim[], string>({
      query: (id) => `claims/view/${id}`,
    }),

    // ******************* AGREEMENTS *******************
    getPropertyInsurancesByUserId: builder.query<IPropertyInsurance[], string>({
      query: (id) => `property-insurance/agreements?individualId=${id}`,
    }),

    addPropertyAgreement: builder.mutation({
      query: (body) => ({
        url: `propertyagreement`,
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),
  }),
});

export const {
  useGetPropertyByUserIdQuery,

  useGetPropertyInsurancesByUserIdQuery,
  useGetPropertyClaimsByUserIdQuery,
  useGetPropertyAgreementsByUserIdQuery,

  useAddPropertyAgreementMutation,
  useAddPropertyInsuranceMutation,
  useExtendPropertyInsuranceMutation,
} = propertyApi;
