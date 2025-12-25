import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { TRAVEL_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const travelApi = createApi({
  reducerPath: 'travel',
  baseQuery: fetchBaseQuery({
    baseUrl: TRAVEL_URL,
  }),
  endpoints: (builder) => ({
    getTravel: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreement: builder.mutation({
      query: (params) => ({
        url: `travel-agreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          // Authorization: `Bearer ${}`,
        },
      }),
    }),
  }),
});

export const { useGetTravelQuery, useAddAgreementMutation } = travelApi;
