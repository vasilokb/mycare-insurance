import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
const travelApi = createApi({
  reducerPath: 'travel',
  baseQuery: fetchBaseQuery({
    baseUrl: '',
  }),
  endpoints: (builder) => ({
    getDraft: builder.query({
      query: (name) => `${name}`,
    }),
  }),
});

export const { useGetDraftQuery } = travelApi;
