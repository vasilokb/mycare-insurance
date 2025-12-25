import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { IOffices } from 'pages/Offices/types/TypesOffices';
// interface Props {
//   id: string;
//   country: string;
//   region: string;
//   district: string;
//   name: string;
// }
// interface Response {
//   results: Props[];
// }
export const newsApi = createApi({
  reducerPath: 'info',
  baseQuery: fetchBaseQuery({
    baseUrl: 'http://172.17.1.36:8000/api/v1/info-service/',
  }),
  tagTypes: ['Offices'],
  endpoints: (builder) => ({
    getInfo: builder.query<IOffices[], string>({
      query: (params) => `${params}`,
      providesTags: (result) =>
        result ? [...result.map(({ id }) => ({ type: 'Offices', id })), 'Offices'] : ['Offices'],
    }),
    getOffice: builder.query<IOffices, string>({
      query: (params) => `${params}`,
      providesTags: (result, error, id) => [{ type: 'Offices', id }],
    }),
    addOffice: builder.mutation({
      query: ({ data, metod, id }) => ({
        url: metod === 'PUT' ? `offices/${id}/` : `offices/${id}`,
        method: metod,
        body: data,
        headers: {
          'Content-Type': 'application/json',
          // Authorization: `Bearer ${}`,
        },
      }),
      invalidatesTags: ['Offices'], // Обновление данных после добавления
    }),
    deleteOffice: builder.mutation({
      query: (params) => ({
        url: `offices/${params}/`,
        method: 'DELETE',
        headers: {
          'Content-Type': 'application/json',
          // Authorization: `Bearer ${}`,
        },
      }),
      invalidatesTags: ['Offices'], // Обновление данных после удаления
    }),
  }),
});

export const { useGetInfoQuery, useAddOfficeMutation, useGetOfficeQuery, useDeleteOfficeMutation } =
  newsApi;
