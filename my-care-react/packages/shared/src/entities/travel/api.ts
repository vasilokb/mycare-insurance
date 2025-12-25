import { travelApiUrl } from './const';
import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';

import { ITravelInsurance } from './types';

const contentType = { 'Content-Type': 'application/json' };

const baseUrl = {
  claim: 'claims',
  insurance: 'insurance',
  agreement: 'agreement',
};
const typeUrl = {
  aviation: 'aviation-',
  travel: 'travel-',
};

const getUrl = (
  insurance: 'claim' | 'insurance' | 'agreement',
  type?: 'aviation' | 'travel'
): string => {
  if (type) {
    return `${typeUrl[type]}${baseUrl[insurance]}`;
  }

  return baseUrl[insurance];
};

export const travelApi = createApi({
  reducerPath: 'travelApi',
  baseQuery: fetchBaseQuery({ baseUrl: travelApiUrl }),
  endpoints: (builder) => ({
    // ******************* COMMON *******************
    getTravelByUserId: builder.query<ITravelInsurance[], { path: string; id: string }>({
      query: ({ id, path }) => `${path}?individualId=${id}`,
    }),

    // ******************* INSURANCES *******************
    getRiskInsurancesByCompanyId: builder.query<ITravelInsurance[], string>({
      query: (id) => `${getUrl('insurance')}/${id}`,
    }),

    addTravelInsurance: builder.mutation({
      query: (body) => ({
        url: getUrl('insurance', 'travel'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    extendTravelInsurance: builder.mutation({
      query: (body) => ({
        url: getUrl('insurance', 'travel') + `/${body?.id}/renew`,
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    addAviationInsurance: builder.mutation({
      query: (body) => ({
        url: getUrl('insurance', 'aviation'),
        method: 'POST',
        headers: { ...contentType },
        body,
      }),
    }),

    // ******************* CLAIMS *******************

    // ******************* AGREEMENTS *******************
    addTravelAgreement: builder.mutation({
      query: (id) => ({
        url: getUrl('agreement', 'travel') + '/' + id,
        method: 'POST',
        headers: { ...contentType },
      }),
    }),

    addAviationAgreement: builder.mutation({
      query: (id) => ({
        url: getUrl('agreement', 'aviation') + '/' + id,
        method: 'POST',
        headers: { ...contentType },
      }),
    }),
  }),
});

export const {
  useGetTravelByUserIdQuery,

  useAddAviationInsuranceMutation,
  useAddTravelInsuranceMutation,
  useExtendTravelInsuranceMutation,
  useGetRiskInsurancesByCompanyIdQuery,

  useAddAviationAgreementMutation,
  useAddTravelAgreementMutation,
} = travelApi;
