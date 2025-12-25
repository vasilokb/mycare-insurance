import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { autoApiUrl } from './const';
import { IAutoClaim, IAutoPolicies, IAutoPolicy, TAutoInstance } from './types';

const claims = 'claims';
const insurances = 'auto-insurance';
const agreements = 'auto-agreement';

type TAutoInstanceName = typeof claims | typeof insurances | typeof agreements;

export const autoApi = createApi({
  reducerPath: 'autoApi',
  baseQuery: fetchBaseQuery({ baseUrl: autoApiUrl }),
  endpoints: (builder) => ({
    // ******************* COMMON *******************
    getAutoById: builder.query<TAutoInstance[], { from: TAutoInstanceName; id: string }>({
      query: ({ from, id }) => ({ url: `${from}/${id}` }),
    }),
    getAutoByUserId: builder.query<TAutoInstance[], { from: TAutoInstanceName; id: string }>({
      query: ({ from, id }) => ({ url: `${from}?individualId=${id}` }),
    }),

    // ******************* AGREEMENTS *******************
    addAutoAgreement: builder.mutation<{ autoAgreementId: string }, string>({
      query: (name) => ({ url: `${agreements}/${name}`, method: 'POST' }),
    }),

    extendAutoAgreement: builder.mutation<{ autoAgreementId: string }, string>({
      query: (name) => ({ url: `${agreements}/${name}`, method: 'POST' }),
    }),

    getAutoPoliciesByUserId: builder.query<IAutoPolicies[], string>({
      query: (id) => `auto-agreement?individual_id=${id}`,
    }),

    // ******************* INSURANCES *******************
    getAutoClaimsById: builder.query<IAutoPolicy[], string>({
      query: (id) => `auto-insurance/${id}`,
    }),
    getAutoPolicyByUserId: builder.query<IAutoPolicy[], string>({
      query: (id) => `auto-insurance/${id}`,
    }),

    // ******************* CLAIMS *******************
    approveAutoPayment: builder.mutation<{ message: string }, string>({
      query: (name) => ({
        url: `${claims}/${name}/approve`,
        method: 'PATCH',
      }),
    }),
    rejectAutoPayment: builder.mutation<{ reasonForRejection: string }, string>({
      query: (name) => ({
        url: `${claims}/${name}/reject`,
        method: 'PATCH',
      }),
    }),
    addAutoPayment: builder.mutation<{ claimId: string }, Partial<IAutoClaim>>({
      query: (body) => ({
        url: `${claims}/submit-autoinsurance`,
        method: 'POST',
        body,
      }),
    }),
  }),
});

export const {
  useGetAutoByIdQuery,
  useGetAutoPoliciesByUserIdQuery,
  useGetAutoByUserIdQuery,
  useGetAutoClaimsByIdQuery,
  useAddAutoAgreementMutation,
  useGetAutoPolicyByUserIdQuery,
  useApproveAutoPaymentMutation,
  useAddAutoPaymentMutation,
  useRejectAutoPaymentMutation,
} = autoApi;
