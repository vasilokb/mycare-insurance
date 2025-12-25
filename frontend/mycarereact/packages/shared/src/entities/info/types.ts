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
  file: string | File | null;
  status: 'DRAFTED' | 'PUBLISHED';
}

export interface IDrafts {
  newsId: string;
  title: string;
  text: string;
  publicationDatetime: string;
  file: string | null;
}

export type VacancyStatus = 'PUBLISHED' | 'DRAFTED' | 'CLOSED';
export type EmploymentType = 'FULL_TIME' | 'PART_TIME';
export type ScheduleType = 'STANDARD' | 'FLEXIBLE' | 'SHIFT';

export interface IVacancy {
  vacancyId: string;
  title: string;
  descriptionShort: string;
  experience: string;
  education: string;
  skills: string;
  salary: number;
  tasks: string;
  offers: string;
  requirements: string;
  publicationDate: string;
  status: VacancyStatus;
  officeId: string;
  employmentType: EmploymentType;
  scheduleType: ScheduleType;
  createdAt: string;
  updatedAt: string;
  contact: {
    contactId: string;
    firstName: string;
    lastName: string;
    email: string;
    phoneNumber: string;
    telegram: string;
  };
  contactName: string;
  contactDto: {
    firstName: string;
    lastName: string;
    email: string;
    phoneNumber: string;
    telegram: string;
  };
  updateVacancyToOfficeRequestDto: {
    officeName: string;
  };
  updateVacancyToContactRequestDto: {
    lastName: string;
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
