import { travelApiUrl as baseUrl } from './const';
import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { ITravelInsurance } from './types';

export const travelApi = createApi({
  reducerPath: 'travelApi',
  baseQuery: fetchBaseQuery({ baseUrl }),
  endpoints: (builder) => ({
    getTravelClaimsByUserId: builder.query<ITravelInsurance[], string>({
      query: (id) => `insurance/${id}`,
    }),
  }),
});

export const { useGetTravelClaimsByUserIdQuery } = travelApi;
