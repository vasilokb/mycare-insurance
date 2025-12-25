export const infoApiUrl = 'http://172.17.1.36:8765/api/v1/info-service-new/';

export const VACANCY_STATUS_ENUM = {
  PUBLISHED: 'PUBLISHED',
  DRAFTED: 'DRAFTED',
  CLOSED: 'CLOSED',
} as const;

export const EMPLOYMENT_TYPE_ENUM = {
  FULL_TIME: 'FULL_TIME',
  PART_TIME: 'PART_TIME',
} as const;

export const SCHEDULE_TYPE_ENUM = {
  STANDARD: 'STANDARD',
  FLEXIBLE: 'FLEXIBLE',
  SHIFT: 'SHIFT',
} as const;

export const VACANCY_STATUS_OPTIONS = [
  { value: VACANCY_STATUS_ENUM.PUBLISHED, label: 'Опубликована' },
  { value: VACANCY_STATUS_ENUM.DRAFTED, label: 'Черновик' },
  { value: VACANCY_STATUS_ENUM.CLOSED, label: 'Закрыта' },
];

export const EMPLOYMENT_TYPE_OPTIONS = [
  { value: EMPLOYMENT_TYPE_ENUM.FULL_TIME, label: 'Полная занятость' },
  { value: EMPLOYMENT_TYPE_ENUM.PART_TIME, label: 'Частичная занятость' },
];

export const SCHEDULE_TYPE_OPTIONS = [
  { value: SCHEDULE_TYPE_ENUM.STANDARD, label: 'Стандартный график' },
  { value: SCHEDULE_TYPE_ENUM.FLEXIBLE, label: 'Гибкий график' },
  { value: SCHEDULE_TYPE_ENUM.SHIFT, label: 'Сменный график' },
];

export const VACANCY_SORT_OPTIONS = [
  { value: 'newest', label: 'Сначала новые' },
  { value: 'oldest', label: 'Сначала старые' },
];

export const STEPS = [
  'Основная информация',
  'Требования и тип занятости',
  'Контакты и место работы',
];
