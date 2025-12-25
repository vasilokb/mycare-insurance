import { IIndividual } from '../user';

export interface ICity {
  cityId: string;
  name: string;
  country: string;
  region: string;
  district: string;
}

export type TWorkDays = 'FIVE_TWO' | 'SIX_ONE' | 'SEVEN_ZERO';

export interface IOffice {
  officeId: string;
  officeName: string;
  email: string;
  countryCode: string;
  phoneNumber: string;
  street: string;
  houseNumber: string;
  buildNumber: string;
  floor: string;
  apartmentNumber: string;
  geoLat: 50.000123;
  geoLon: 100.3214;
  startTimeWeekday: string;
  endTimeWeekday: string;
  workDays: TWorkDays;
  photoUrl: string;
  lunchStartWeekday: string;
  lunchEndWeekday: string;
  startTimeWeekend: string;
  endTimeWeekend: string;
  lunchStartWeekend: string;
  lunchEndWeekend: string;
  createdAt: string;
  updatedAt: string;
  city: ICity;
}

export type IFaqTag = 'AUTO' | 'PROPERTY' | 'DMS' | 'RISK' | 'TRAVEL';

export interface IFaq {
  question: string;
  answer: string;
  faqNumber: number;
  tag: IFaqTag;
}

export interface INews {
  newsId: string;
  title: string;
  text: string;
  publicationDatetime: string;
  file: string | null;
}

export interface IVacancy {
  vacancyId: string;
  title: string;
  descriptionShort: string;
  salary: string;
  tasks: string;
  offers: string;
  requirements: string;
  publicationDate: string;
  contact: {
    contactId: string;
    firstName: string;
    lastName: string;
    email: string;
    phoneNumber: string;
    telegram: string;
  };
}

export type TReviewStatus = 'NEW' | 'PUBLISHED' | 'BLOCKED';

export interface IReview<U = string> {
  feedbackId: string;
  userId: U;
  shortName: string;
  text: string;
  rating: string;
  startDatetime: string;
  insuranceSpecialistId: string;
  updateDatetime: string;
  insResponse: string | null;
  status: TReviewStatus;
}

export type TFullReview = IReview<IIndividual>;

export type TInfoInstance = INews | IFaq | IOffice | IVacancy | ICity | TFullReview;
