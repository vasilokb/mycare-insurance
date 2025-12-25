import { createApi, fetchBaseQuery } from '@reduxjs/toolkit/query/react';
import { ICity, IFaq, IFaqTag, INews, IOffice, IVacancy, TFullReview } from './types';
import { infoApiUrl } from './const';
import { IFullResponse, IFullResponseVacancy, IQuery } from '../../types';
import { getLocalData, saveLocalData, NewsAppData } from './mockNewsLocalStorage';
import { apiUtils } from '../../utils';
import { v4 as uuidv4 } from 'uuid';

export const infoApi = createApi({
  reducerPath: 'infoApi',
  baseQuery: fetchBaseQuery({
    baseUrl: infoApiUrl,
  }),
  tagTypes: ['Faqs', 'News', 'Vacancies', 'Cities', 'Feedback', 'Offices'],
  endpoints: (builder) => ({
    getFaqs: builder.query<IFaq[], IFaqTag | undefined>({
      query: (tag) => `faqs${tag ? '?tag=' + tag : ''}`,
      providesTags: ['Faqs'],
    }),
    // TODO - сделать запросы в бд для news как будет готов бэк
    getNews: builder.query<IFullResponse<INews>, Partial<IQuery>>({
      query: (query) => `news?${apiUtils.formQuery(query)}`,
      providesTags: ['News'],
    }),
    // временные запросы для работы с ls
    getNewsLocal: builder.query<INews[], void>({
      queryFn: () => {
        try {
          const { news } = getLocalData();
          return { data: news };
        } catch (error) {
          console.error(error);
          return {
            error,
          };
        }
      },
      providesTags: ['News'],
    }),
    addNews: builder.mutation<INews, Partial<INews>>({
      queryFn: (draft) => {
        try {
          const storageData = getLocalData();
          const newDraft = {
            ...draft,
            newsId: uuidv4(),
            status: 'DRAFTED',
            publicationDatetime: draft.publicationDatetime,
          } as INews;
          const updatedData: NewsAppData = {
            news: [...storageData.news, newDraft],
          };
          saveLocalData(updatedData);
          return { data: newDraft };
        } catch (error) {
          console.error(error);
          return {
            error,
          };
        }
      },
      invalidatesTags: ['News'],
    }),
    deleteNews: builder.mutation<void, string>({
      queryFn: (id) => {
        try {
          const storageData = getLocalData();
          const updatedItems = storageData.news.filter((item) => item.newsId !== id);
          const updatedData: NewsAppData = {
            news: updatedItems,
          };
          saveLocalData(updatedData);
          return { data: undefined };
        } catch (error) {
          console.error(error);
          return {
            error,
          };
        }
      },
      invalidatesTags: ['News'],
    }),
    publishNews: builder.mutation<INews, string>({
      queryFn: (id) => {
        try {
          const storageData = getLocalData();
          const itemIndex = storageData.news.findIndex((item) => item.newsId === id);
          if (itemIndex === -1) {
            throw new Error('Элемент не найден');
          }
          const publishedItem = {
            ...storageData.news[itemIndex],
            status: 'PUBLISHED',
            publicationDatetime: new Date().toISOString(),
          } as INews;
          const updatedItems = [...storageData.news];
          updatedItems[itemIndex] = publishedItem;
          const updatedData: NewsAppData = {
            news: updatedItems,
          };
          saveLocalData(updatedData);
          return { data: publishedItem };
        } catch (error) {
          console.error(error);
          return {
            error,
          };
        }
      },
      invalidatesTags: ['News'],
    }),
    updateNews: builder.mutation<INews, { id: string; data: Partial<INews> }>({
      queryFn: ({ id, data }) => {
        try {
          const storageData = getLocalData();
          const itemIndex = storageData.news.findIndex((item) => item.newsId === id);
          if (itemIndex === -1) {
            throw new Error('Элемент не найден');
          }
          const updatedItem = {
            ...storageData.news[itemIndex],
            ...data,
            publicationDatetime: data.publicationDatetime,
          } as INews;
          const updatedItems = [...storageData.news];
          updatedItems[itemIndex] = updatedItem;
          const updatedData: NewsAppData = {
            news: updatedItems,
          };
          saveLocalData(updatedData);
          return { data: updatedItem };
        } catch (error) {
          console.error(error);
          return {
            error,
          };
        }
      },
      invalidatesTags: ['News'],
    }),
    getOffices: builder.query<IOffice[], void>({
      query: () => 'offices',
      providesTags: ['Offices'],
    }),
    getVacancies: builder.query<IVacancy[], void>({
      query: () => 'vacancies',
      providesTags: ['Vacancies'],
    }),
    getVacanciesByParams: builder.query<IFullResponseVacancy<IVacancy>, Partial<IQuery>>({
      query: (query) => `vacancies/list?${apiUtils.formQuery(query)}`,
      providesTags: ['Vacancies'],
    }),
    addVacancy: builder.mutation({
      query: ({ data, method }) => ({
        url: method === 'POST' ? `vacancies` : `vacancies`,
        method,
        body: {
          ...data,
        },
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Vacancies'],
    }),
    deleteVacancy: builder.mutation<void, string | string[]>({
      query: (ids) => {
        if (Array.isArray(ids)) {
          return {
            url: `vacancies`,
            method: 'DELETE',
            body: { vacancyIds: ids },
            headers: { 'Content-Type': 'application/json' },
          };
        } else {
          return {
            url: `vacancies/${ids}`,
            method: 'DELETE',
          };
        }
      },
      invalidatesTags: ['Vacancies'],
    }),
    updateVacancy: builder.mutation({
      query: ({ data, id }) => ({
        url: `vacancies/vacancies/${id}`,
        method: 'PUT',
        body: data,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Vacancies'],
    }),
    updateVacancyStatus: builder.mutation({
      query: ({ data, id }) => ({
        url: `vacancies/vacancies/${id}`,
        method: 'PATCH',
        body: data,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Vacancies'],
    }),
    getReviews: builder.query<TFullReview[], string>({
      query: (status) => `feedback/${status}`,
      providesTags: ['Feedback'],
    }),
    addReview: builder.mutation({
      query: ({ data, method, id }) => ({
        url: method === 'PATCH' ? `feedback/${id}` : `feedback`,
        method,
        body: data,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Feedback'],
    }),
    getCities: builder.query<ICity[], void>({
      query: () => 'cities',
      providesTags: ['Cities'],
    }),
    addOffice: builder.mutation({
      query: ({ data, method, id }) => ({
        url: method === 'PUT' ? id : `offices`,
        method,
        body: data,
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Offices'],
    }),
    deleteOffice: builder.mutation({
      query: (params) => ({
        url: `offices/${params}`,
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' },
      }),
      invalidatesTags: ['Offices'],
    }),
  }),
});

export const {
  useGetReviewsQuery,
  useAddReviewMutation,

  useGetFaqsQuery,

  useGetNewsQuery,
  useGetNewsLocalQuery,
  useDeleteNewsMutation,
  useAddNewsMutation,
  usePublishNewsMutation,
  useUpdateNewsMutation,

  useGetCitiesQuery,

  useGetVacanciesQuery,
  useGetVacanciesByParamsQuery,
  useAddVacancyMutation,
  useDeleteVacancyMutation,
  useUpdateVacancyMutation,
  useUpdateVacancyStatusMutation,

  useGetOfficesQuery,
  useAddOfficeMutation,
  useDeleteOfficeMutation,
} = infoApi;
