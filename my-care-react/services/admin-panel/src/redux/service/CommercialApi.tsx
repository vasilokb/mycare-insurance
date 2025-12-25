import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { PROPERTY_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const commercialApi = createApi({
  reducerPath: 'commercial',
  baseQuery: fetchBaseQuery({
    baseUrl: PROPERTY_URL,
  }),
  endpoints: (builder) => ({
    getCommercial: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementCommercial: builder.mutation({
      query: (params) => ({
        url: `propertyagreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
      }),
    }),
  }),
});

export const { useGetCommercialQuery, useAddAgreementCommercialMutation } = commercialApi;
