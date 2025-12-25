import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { IMapOffices } from 'pages/Map/types/MapTypes';
// import { IGetOffices } from 'pages/Map/types/MapTypes';
interface IReviews {
  id: string;
  user_id: string;
  is_individual: boolean;
  first_name: string;
  last_name: string;
  short_name: string;
  text: string;
  rating: string;
  start_datetime: string;
}
export const infoServiceApi = createApi({
  reducerPath: 'infoService',
  baseQuery: fetchBaseQuery({
    baseUrl: 'http://172.17.1.36:8000/api/v1/info-service',
  }),
  endpoints: (builder) => ({
    getInfoService: builder.query({
      query: (params) => `${params}`,
      transformResponse: (response: IMapOffices[]) => response,
    }),
    addReview: builder.mutation<unknown, IReviews>({
      query: (data: IReviews) => ({
        url: `feedbacks/`,
        method: 'POST',
        body: data,
        headers: {
          'Content-Type': 'application/json',
          // Authorization: `Bearer ${}`,
        },
      }),
    }),
  }),
});

export const { useGetInfoServiceQuery, useAddReviewMutation } = infoServiceApi;
