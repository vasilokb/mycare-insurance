// import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
// import { travelApiUrl as baseUrl } from './const';
// import { ITravelInsurance } from './types';

// export const travelApi = createApi({
//   reducerPath: 'travelApi',
//   baseQuery: fetchBaseQuery({ baseUrl }),
//   endpoints: (builder) => ({
//     getTravelClaimsByUserId: builder.query<ITravelInsurance[], string>({
//       query: (id) => `insurance/${id}`,
//     }),
//     getTravelPoliciesByUserId: builder.query({
//       query: (id) => `agreements?individualId=${id}`,
//     }),
//   }),
// });

// export const { useGetTravelClaimsByUserIdQuery, useGetTravelPoliciesByUserIdQuery } = travelApi;
