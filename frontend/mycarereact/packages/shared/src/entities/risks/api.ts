import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { risksApiUrl } from './const';
import { IRiskAgreement, IRiskClaim } from './types';

const contentType = { 'Content-Type': 'application/json' };

const baseUrl = {
  claim: 'claims',
  insurance: 'insurance',
  agreement: 'risk-agreement',
};
const typeUrl = {
  cargo: 'cargo',
  ciw: 'construction-installation',
};

const getUrl = (insurance: 'claim' | 'insurance' | 'agreement', type?: 'ciw' | 'cargo'): string => {
  if (type) {
    return `${baseUrl[insurance]}/${typeUrl[type]}`;
  }

  return baseUrl[insurance];
};

export const riskApi = createApi({
  reducerPath: 'risksApi',
  baseQuery: fetchBaseQuery({ baseUrl: risksApiUrl }),
  endpoints: (builder) => ({
    // ******************* COMMON *******************
    // getRiskByUserId: builder.query<TRiskInstance[], { path: string; id: string }>({
    //   query: ({ id, path }) => `${path}?individualId=${id}`,
    // }),

    // ******************* INSURANCES *******************
    getRiskInsurancesByCompanyId: builder.query<IRiskAgreement[], string>({
      query: (id) => `${getUrl('insurance')}/${id}`,
    }),

    addCargoInsurance: builder.mutation({
      query: (body) => ({
        url: getUrl('insurance', 'cargo'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    addCiwInsurance: builder.mutation({
      query: (body) => ({
        url: getUrl('insurance', 'ciw'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    // ******************* CLAIMS *******************
    getRiskClaimsByCompanyId: builder.query<IRiskClaim[], string>({
      query: (id) => `${getUrl('claim')}/${id}`,
    }),

    addCargoClaim: builder.mutation({
      query: (body) => ({
        url: getUrl('claim', 'cargo'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    // ******************* AGREEMENTS *******************
    addCiwAgreement: builder.mutation({
      query: (body) => ({
        url: getUrl('agreement', 'ciw'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),
  }),
});

export const {
  useAddCargoInsuranceMutation,
  useAddCiwInsuranceMutation,
  useGetRiskInsurancesByCompanyIdQuery,

  useAddCargoClaimMutation,
  useGetRiskClaimsByCompanyIdQuery,

  useAddCiwAgreementMutation,
} = riskApi;
