import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { PROPERTY_URL } from 'pages/Contracts/constants/url';
import { ITravelData } from 'pages/Contracts/types/typesTravel';

export const buildingApi = createApi({
  reducerPath: 'building',
  baseQuery: fetchBaseQuery({
    baseUrl: PROPERTY_URL,
  }),
  endpoints: (builder) => ({
    getBuilding: builder.query<ITravelData[], string>({
      query: (name) => `${name}`,
    }),
    addAgreementBuilding: builder.mutation({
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

export const { useGetBuildingQuery, useAddAgreementBuildingMutation } = buildingApi;
