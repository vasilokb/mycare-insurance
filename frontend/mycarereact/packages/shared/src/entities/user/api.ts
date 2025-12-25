import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { userApiUrl } from './consts';
import { IUserDocument, TUserEntity } from './types';
import { lsKeys } from '../../consts';

export const userApi = createApi({
  reducerPath: 'userApi',
  baseQuery: fetchBaseQuery({
    baseUrl: userApiUrl,
    prepareHeaders(headers) {
      headers.append('X-User-TimeZone', String(new Date().getTimezoneOffset() * 60));
      const token = localStorage.getItem(lsKeys.jwt);
      if (token) {
        headers.set('Authorization', `Bearer ${token}`);
      }
      return headers;
    },
  }),
  tagTypes: ['Users', 'Employee', 'User'],
  endpoints: (builder) => ({
    getUser: builder.query<TUserEntity, string>({
      query: (id: string) => `/users/${id}`,
      providesTags: ['User'],
    }),
    getUsers: builder.query<TUserEntity[], void>({
      query: () => 'users',
      providesTags: ['Users'],
    }),
    addEmployee: builder.mutation({
      query: ({ data }) => ({
        url: 'registration/employee',
        method: 'POST',
        body: data,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Employee', 'Users'],
    }),
    updateUser: builder.mutation<TUserEntity, TUserEntity>({
      query: (userData) => ({
        url: `/users/${userData.id}`,
        method: 'PATCH',
        body: userData,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Users'],
    }),
    updateUserPassport: builder.mutation<IUserDocument, TUserEntity>({
      query: (userData) => ({
        url: `/individuals-passport-updates`,
        method: 'PATCH',
        body: userData,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Users'],
    }),
  }),
});

export const {
  useGetUsersQuery,
  useAddEmployeeMutation,
  useGetUserQuery,
  useLazyGetUserQuery,
  useUpdateUserPassportMutation,
  endpoints: userEndpoints,
} = userApi;
