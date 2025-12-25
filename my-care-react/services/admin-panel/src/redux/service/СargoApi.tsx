import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { RISK_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const cargoApi = createApi({
  reducerPath: 'cargo',
  baseQuery: fetchBaseQuery({
    baseUrl: RISK_URL,
  }),
  endpoints: (builder) => ({
    getCargo: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementCargo: builder.mutation({
      query: (params) => ({
        url: `agreements/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
      }),
    }),
  }),
});

export const { useGetCargoQuery, useAddAgreementCargoMutation } = cargoApi;
