import { EmploymentType, ScheduleType, VacancyStatus } from './TypesVacancy';

export const EMPLOYMENT_TYPES: { value: EmploymentType; label: string }[] = [
  { value: 'FULL_TIME', label: 'Полная занятость' },
  { value: 'PART_TIME', label: 'Частичная занятость' },
];

export const SCHEDULE_TYPES: { value: ScheduleType; label: string }[] = [
  { value: 'STANDARD', label: 'Стандартный график' },
  { value: 'FLEXIBLE', label: 'Гибкий график' },
  { value: 'SHIFT', label: 'Сменный график' },
];

export const VACANCY_STATUS: { value: VacancyStatus; label: string }[] = [
  { value: 'PUBLISHED', label: 'Опубликована' },
  { value: 'DRAFTED', label: 'Черновик' },
  { value: 'CLOSED', label: 'Закрыта' },
];

export const STEPS: string[] = ['Основная информация', 'Требования к кандидату', 'Детали вакансии'];

export const FIRST_STEP_FIELDS: string[] = ['title', 'descriptionShort'];
export const SECOND_STEP_FIELDS: string[] = ['education', 'experience', 'skills'];
export const THIRD_STEP_FIELDS: string[] = [
  'tasks',
  'offers',
  'requirements',
  'employmentType',
  'scheduleType',
  'salary',
  'status',
  'officeId',
  'contactDto.firstName',
  'contactDto.lastName',
  'contactDto.email',
  'contactDto.phoneNumber',
  'contactDto.telegram',
  'updateVacancyToOfficeRequestDto.officeName',
  'updateVacancyToContactRequestDto.lastName',
];
