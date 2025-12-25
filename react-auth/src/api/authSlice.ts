import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { IAuthResponse, ICredentials, ISignUpCredentials } from 'types/auth.types';

export const authApiSlice = createApi({
  reducerPath: 'authApiSlice',
  baseQuery: fetchBaseQuery({ baseUrl: 'https://jsonplaceholder.typicode.com/posts' }),
  endpoints: (builder) => ({
    signUp: builder.mutation<IAuthResponse, ISignUpCredentials>({
      query: (form) => ({
        url: '/sign-up',
        method: 'POST',
        body: form,
      }),
    }),
    logIn: builder.mutation<IAuthResponse, ICredentials>({
      query: (form) => ({
        url: '/log-in',
        method: 'POST',
        body: form,
      }),
    }),
    confirmEmail: builder.mutation<void, string>({
      query: (code: string) => ({
        url: '/confirm',
        method: 'POST',
        body: code,
      }),
    }),
  }),
});

export const { useSignUpMutation, useLogInMutation, useConfirmEmailMutation } = authApiSlice;
