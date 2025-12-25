import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { ISignUpCredentials } from 'types/auth.types';

interface IGetUserBy {
  // by keyof IUser
  by: string;
  value: string;
}

export const userApiSlice = createApi({
  reducerPath: 'userApiSlice',
  baseQuery: fetchBaseQuery({ baseUrl: 'https://jsonplaceholder.typicode.com/posts' }),
  endpoints: (builder) => ({
    getUserBy: builder.query<ISignUpCredentials, IGetUserBy>({
      query: ({ by, value }) => ({
        url: `/user?filter=${by}==${value}`,
        method: 'GET',
      }),
    }),
    updateUser: builder.mutation<ISignUpCredentials, ISignUpCredentials & { id: string }>({
      query: (data) => ({
        url: `/user`,
        method: 'PATCH',
        body: data,
      }),
    }),
  }),
});

export const { useGetUserByQuery, useUpdateUserMutation } = userApiSlice;
