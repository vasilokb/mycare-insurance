import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { PROPERTY_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const houseApi = createApi({
  reducerPath: 'house',
  baseQuery: fetchBaseQuery({
    baseUrl: PROPERTY_URL,
  }),
  endpoints: (builder) => ({
    getHouse: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementHouse: builder.mutation({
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

export const { useGetHouseQuery, useAddAgreementHouseMutation } = houseApi;
