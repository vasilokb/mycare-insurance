import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { AUTO_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const autoApi = createApi({
  reducerPath: 'auto',
  baseQuery: fetchBaseQuery({
    baseUrl: AUTO_URL,
  }),
  endpoints: (builder) => ({
    getAuto: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementAuto: builder.mutation({
      query: (params) => ({
        url: `auto-agreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: { agreementId: params },
      }),
    }),
  }),
});

export const { useGetAutoQuery, useAddAgreementAutoMutation } = autoApi;
