import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import {
  IAuthResponse,
  ICredentials,
  ISignUpCompany,
  ISignUpCredentials,
  ISignUpIndividual,
} from './types';
import { baseUrl } from './consts';
import { ICompany, IEmployee, IIndividual } from '../user';
import { phoneUtils } from '../../utils';
import tokenService from '@packages/shared/src/lib/tokenService';
import type { BaseQueryFn, FetchArgs, FetchBaseQueryError } from '@reduxjs/toolkit/query';

const baseQuery = fetchBaseQuery({
  baseUrl,
  credentials: 'include',
  prepareHeaders: (headers) => {
    headers.append('X-User-TimeZone', String(new Date().getTimezoneOffset() * 60));

    const token = tokenService.getAccessToken();
    if (token) {
      headers.set('Authorization', `Bearer ${token}`);
    }
    return headers;
  },
});

// обновление access-токена
const baseQueryWithReauth: BaseQueryFn<string | FetchArgs, unknown, FetchBaseQueryError> = async (
  args,
  api,
  extraOptions
) => {
  let result = await baseQuery(args, api, extraOptions);

  if (result.error && result.error.status === 401) {
    console.warn('⚠️ Access token expired, trying refresh...');

    const refreshResult = await baseQuery(
      {
        url: 'auth/refresh',
        method: 'POST',
      },
      api,
      extraOptions
    );

    if (refreshResult.data) {
      const data = refreshResult.data as IAuthResponse;

      // сохраняем новый access-токен
      if (data.jwtToken) {
        tokenService.setTokens(data.jwtToken);
        console.info('✅ Token refreshed');
      }

      result = await baseQuery(args, api, extraOptions);
    } else {
      console.error('❌ Refresh failed, clearing tokens...');
      tokenService.clearTokens();
      window.location.href = '/login';
    }
  }

  return result;
};

export const authApiSlice = createApi({
  reducerPath: 'authApiSlice',
  baseQuery: baseQueryWithReauth,
  endpoints: (builder) => ({
    signUp: builder.mutation<IAuthResponse<IIndividual>, ISignUpIndividual>({
      query: (form) => ({
        url: 'registration/individual',
        method: 'POST',
        body: form,
      }),
    }),
    signUpLegal: builder.mutation<IAuthResponse<ICompany>, ISignUpCompany>({
      query: (form) => ({
        url: 'registration/company',
        method: 'POST',
        body: form,
      }),
    }),
    signUpEmployee: builder.mutation<IAuthResponse<IEmployee>, ISignUpCredentials>({
      query: (form) => ({
        url: 'registration/employee',
        method: 'POST',
        body: form,
      }),
    }),
    logIn: builder.mutation<IAuthResponse, ICredentials>({
      query: (form) => {
        const isPhone = form.login?.substring?.(0, 1) === '+';

        const body: {
          password: string;
          phone?: string;
          email?: string;
        } = { password: form.password };

        if (isPhone) {
          body.phone = '+7' + phoneUtils.getClearPhone(form.login);
        } else {
          body.email = form.login;
        }

        return {
          url: 'auth' + (isPhone ? '/phone' : ''),
          method: 'POST',
          body,
        };
      },
      async onQueryStarted(_, { queryFulfilled }) {
        try {
          const { data } = await queryFulfilled;
          if (data?.jwtToken) {
            tokenService.setTokens(data.jwtToken);
          }
        } catch (err) {
          console.error('Login failed', err);
        }
      },
    }),
    refresh: builder.mutation<IAuthResponse, void>({
      query: () => ({
        url: `auth/refresh`,
        method: 'POST',
      }),
    }),
    logout: builder.mutation<void, void>({
      query: () => ({
        url: `auth/logout`,
        method: 'POST',
      }),
      async onQueryStarted(_, { queryFulfilled }) {
        try {
          await queryFulfilled;
        } finally {
          tokenService.clearTokens();
        }
      },
    }),
    resetPassword: builder.mutation<void, string>({
      query: (login: string) => ({
        url: `auth/restore-password?email=${login}`,
        method: 'POST',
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

export const {
  useSignUpMutation,
  useLogInMutation,
  useSignUpEmployeeMutation,
  useSignUpLegalMutation,
  useResetPasswordMutation,
  useConfirmEmailMutation,
  useRefreshMutation,
} = authApiSlice;
