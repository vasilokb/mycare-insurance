import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { dmsApiUrl } from './consts';
import { TDmsInstance } from './types';

const claims = 'claims';
const insurances = 'insurance';
const agreements = 'agreement';

type TDmsInstanceName = typeof claims | typeof insurances | typeof agreements;

export const dmsApi = createApi({
  reducerPath: 'dmsApi',
  baseQuery: fetchBaseQuery({ baseUrl: dmsApiUrl }),
  endpoints: (builder) => ({
    // ******************* COMMON *******************
    getDmsById: builder.query<TDmsInstance[], { from: TDmsInstanceName; id: string }>({
      query: ({ from, id }) => `${from}/${id}`,
    }),
    getDmsByUserId: builder.query<TDmsInstance[], { from: TDmsInstanceName; id: string }>({
      query: ({ from, id }) => `${from}?individualId=${id}`,
    }),

    // ******************* AGREEMENTS *******************
    addAgreementDMS: builder.mutation({
      query: (params) => ({
        url: `${agreements}/${params}`,
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
      }),
    }),
  }),
});

export const { useGetDmsByIdQuery, useGetDmsByUserIdQuery, useAddAgreementDMSMutation } = dmsApi;
