import { createApi, fetchBaseQuery } from "@reduxjs/toolkit/query/react";

import { IOffices } from "./types";
import { newsApiUrl } from "./const";

export const newsApi = createApi({
  reducerPath: "newsApi",
  baseQuery: fetchBaseQuery({
    baseUrl: newsApiUrl,
  }),
  tagTypes: ["Offices"],
  endpoints: (builder) => ({
    getInfo: builder.query<IOffices[], string>({
      query: (params) => `${params}`,
      providesTags: (result) =>
        result
          ? result.map(({ id }) => ({ type: "Offices", id }))
          : ["Offices"],
    }),
    getOffice: builder.query<IOffices, string>({
      query: (params) => `${params}`,
      providesTags: (result, error, id) => [{ type: "Offices", id }],
    }),
    addOffice: builder.mutation({
      query: ({ data, metod, id }) => ({
        url: metod === "PUT" ? `offices/${id}/` : `offices/${id}`,
        method: metod,
        body: data,
        headers: {
          "Content-Type": "application/json",
          // Authorization: `Bearer ${}`,
        },
      }),
      invalidatesTags: ["Offices"], // Обновление данных после добавления
    }),
    deleteOffice: builder.mutation({
      query: (params) => ({
        url: `offices/${params}/`,
        method: "DELETE",
        headers: {
          "Content-Type": "application/json",
          // Authorization: `Bearer ${}`,
        },
      }),
      invalidatesTags: ["Offices"], // Обновление данных после удаления
    }),
  }),
});

export const {
  useGetInfoQuery,
  useAddOfficeMutation,
  useGetOfficeQuery,
  useDeleteOfficeMutation,
} = newsApi;
