// import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
// import { autoApiUrl } from './const';
// import { IAutoPolicy } from './types';

// export const autoApi = createApi({
//   reducerPath: 'autoApi',
//   baseQuery: fetchBaseQuery({ baseUrl: autoApiUrl }),
//   endpoints: (builder) => ({
//     getAutoClaimsById: builder.query<IAutoPolicy[], string>({
//       query: (id) => `auto-insurance/${id}`,
//     }),
//     getAutoPolicyByUserId: builder.query<IAutoPolicy[], string>({
//       query: (id) => `auto-insurance/${id}`,
//     }),
//   }),
// });

// export const { useGetAutoClaimsByIdQuery, useGetAutoPolicyByUserIdQuery } = autoApi;
