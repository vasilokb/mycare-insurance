import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

interface ICodeApi {
  code: number;
  by: 'email' | 'phone';
}

export const codeApiSlice = createApi({
  reducerPath: 'codeApiSlice',
  baseQuery: fetchBaseQuery({ baseUrl: 'https://jsonplaceholder.typicode.com/posts' }),
  endpoints: (builder) => ({
    sendCode: builder.mutation<void, ICodeApi>({
      query: (code) => ({
        url: '/confirm',
        method: 'POST',
        body: code,
      }),
    }),
    checkCode: builder.mutation<boolean, ICodeApi>({
      query: (code) => ({
        url: '/check',
        method: 'POST',
        body: code,
      }),
    }),
  }),
});

export const { useCheckCodeMutation, useSendCodeMutation } = codeApiSlice;
