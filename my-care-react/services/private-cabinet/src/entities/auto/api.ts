import { autoApiUrl } from './const';
import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { IAutoPolicy } from './types';

export const autoApi = createApi({
  reducerPath: 'autoApi',
  baseQuery: fetchBaseQuery({ baseUrl: autoApiUrl }),
  endpoints: (builder) => ({
    getPolicyById: builder.query<IAutoPolicy, string>({
      query: (id) => `claims/${id}`,
    }),
  }),
});

export const { useGetPolicyByIdQuery } = autoApi;
