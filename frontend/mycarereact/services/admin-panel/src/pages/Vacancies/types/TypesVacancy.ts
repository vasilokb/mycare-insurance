import { z } from 'zod';
import { VacancyScheme } from '../validator/schemeVacancy';
import {
  VACANCY_STATUS_ENUM,
  EMPLOYMENT_TYPE_ENUM,
  SCHEDULE_TYPE_ENUM,
} from '@packages/shared/src/entities/info/const';

export type VacancyStatus = z.infer<(typeof VACANCY_STATUS_ENUM)[keyof typeof VACANCY_STATUS_ENUM]>;
export type EmploymentType = z.infer<
  (typeof EMPLOYMENT_TYPE_ENUM)[keyof typeof EMPLOYMENT_TYPE_ENUM]
>;
export type ScheduleType = z.infer<(typeof SCHEDULE_TYPE_ENUM)[keyof typeof SCHEDULE_TYPE_ENUM]>;

export type VacancyForm = z.infer<typeof VacancyScheme>;

export interface IVacancyProps {
  moveBackward?: () => void;
  moveForward?: () => void;
  method?: string;
  id?: string;
}

export interface IError {
  data: string;
  error: string;
  originalStatus: string;
  status: string;
}

export type DateSortOrder = 'newest' | 'oldest' | undefined;
export type StatusFilter = VacancyStatus | 'ALL';
