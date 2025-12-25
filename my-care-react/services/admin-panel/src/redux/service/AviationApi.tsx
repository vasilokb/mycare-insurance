import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { TRAVEL_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const aviationApi = createApi({
  reducerPath: 'aviation',
  baseQuery: fetchBaseQuery({
    baseUrl: TRAVEL_URL,
  }),
  endpoints: (builder) => ({
    getAviation: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementAviation: builder.mutation({
      query: (params) => ({
        url: `aviation-agreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
      }),
    }),
  }),
});

export const { useGetAviationQuery, useAddAgreementAviationMutation } = aviationApi;
