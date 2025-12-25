import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { RISK_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const constructionWorkApi = createApi({
  reducerPath: 'constructionWork',
  baseQuery: fetchBaseQuery({
    baseUrl: RISK_URL,
  }),
  endpoints: (builder) => ({
    getConstructionWork: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementConstructionWork: builder.mutation({
      query: (params) => ({
        url: `risksagreement/${params}`,
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
      }),
    }),
  }),
});

export const { useGetConstructionWorkQuery, useAddAgreementConstructionWorkMutation } =
  constructionWorkApi;
