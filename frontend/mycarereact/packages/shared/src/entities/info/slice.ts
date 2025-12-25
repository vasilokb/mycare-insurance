import { createSlice, Draft, PayloadAction } from '@reduxjs/toolkit';

import { ICity, IFaq, INews, IOffice, TFullReview, IVacancy, TInfoInstance } from './types';

import { updateItemInArray } from '../../utils';
import { ICrudDto } from '../../types';

export interface IInfoSliceState {
  faqs: IFaq[];
  news: INews[];
  drafts: INews[];
  offices: IOffice[];
  vacancies: IVacancy[];
  cities: ICity[];
  reviews: TFullReview[];
}

const initialState: IInfoSliceState = {
  faqs: [],
  news: [],
  drafts: [],
  offices: [],
  cities: [],
  vacancies: [],
  reviews: [],
};

export const infoSlice = createSlice({
  name: 'infoSlice',
  initialState,
  reducers: {
    setInfoFaqs: (state, action: PayloadAction<Partial<IFaq[]>>) => {
      state.faqs = [...action.payload];
    },
    setInfoNews: (state, action: PayloadAction<Partial<INews[]>>) => {
      state.news = [...action.payload];
    },
    setInfoDrafts: (state, action: PayloadAction<Partial<INews[]>>) => {
      state.drafts = [...action.payload];
    },
    setInfoOffices: (state, action: PayloadAction<Partial<IOffice[]>>) => {
      state.offices = [...action.payload];
    },
    setInfoVacancies: (state, action: PayloadAction<Partial<IVacancy[]>>) => {
      state.vacancies = [...action.payload];
    },
    setInfoCities: (state, action: PayloadAction<Partial<ICity[]>>) => {
      state.cities = [...action.payload];
    },
    setInfoReviews: (state, action: PayloadAction<Partial<TFullReview[]>>) => {
      state.reviews = [...action.payload];
    },
    updateInfo: (state, action: PayloadAction<ICrudDto<IInfoSliceState, TInfoInstance>>) => {
      const updatedArray = updateItemInArray(
        action.payload.key,
        action.payload.data,
        state[action.payload.name]
      ) as Draft<ICity>[] &
        Draft<TFullReview>[] &
        Draft<IVacancy>[] &
        Draft<IFaq>[] &
        Draft<INews>[] &
        Draft<IOffice>[];

      state[action.payload.name] = updatedArray;
    },
  },
});

export const {
  setInfoFaqs,
  setInfoNews,
  setInfoDrafts,
  setInfoOffices,
  setInfoCities,
  setInfoVacancies,
  setInfoReviews,
  updateInfo,
} = infoSlice.actions;
