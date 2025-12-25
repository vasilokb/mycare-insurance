import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { PROPERTY_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const flatApi = createApi({
  reducerPath: 'flat',
  baseQuery: fetchBaseQuery({
    baseUrl: PROPERTY_URL,
  }),
  endpoints: (builder) => ({
    getFlat: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementFlat: builder.mutation({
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

export const { useGetFlatQuery, useAddAgreementFlatMutation } = flatApi;
