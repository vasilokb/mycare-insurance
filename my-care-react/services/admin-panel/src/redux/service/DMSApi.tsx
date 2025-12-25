import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { DMS_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const DMSApi = createApi({
  reducerPath: 'DMS',
  baseQuery: fetchBaseQuery({
    baseUrl: DMS_URL,
  }),
  endpoints: (builder) => ({
    getDMS: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementDMS: builder.mutation({
      query: (params) => ({
        url: `agreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
      }),
    }),
  }),
});

export const { useGetDMSQuery, useAddAgreementDMSMutation } = DMSApi;
