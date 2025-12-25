import { z } from 'zod';

export const VacancyStatusEnum = z.enum(['PUBLISHED', 'DRAFTED', 'CLOSED']);
export const EmploymentTypeEnum = z.enum(['FULL_TIME', 'PART_TIME']);
export const ScheduleTypeEnum = z.enum(['STANDARD', 'FLEXIBLE', 'SHIFT']);

const defaultSchema = z
  .string()
  .min(1, { message: 'Поле не может быть пустым' })
  .max(255, { message: 'Длина текста не должна превышать 255 символов' })
  .regex(/^[а-яА-Яa-zA-Z0-9\s\-\s.,()№""«»]*$/, {
    message:
      'Поле должно содержать значения в формате а-яА-Я или a-zA-Z или 0-9, а также разрешается вводить пробелы, тире, кавычки ("" и «»), точки, запятые, скобки, и знак №.',
  });

export const schemeStepThreeVacancy = z.object({
  employmentType: EmploymentTypeEnum,
  scheduleType: ScheduleTypeEnum,
  officeName: defaultSchema,
  salary: z.coerce.number().min(1, 'Заработная плата должна быть указана и быть положительной'),
  status: VacancyStatusEnum,
});
