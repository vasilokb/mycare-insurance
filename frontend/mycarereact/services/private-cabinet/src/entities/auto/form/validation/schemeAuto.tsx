import { getNYearsAgoDate } from 'shared/utils/date/dateUtils';
import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeAuto = z.object({
  dateOfBirth: defaultValidationSchema.refine(
    (value) => value <= getNYearsAgoDate(18) && value >= getNYearsAgoDate(70),
    'Допустимый возраст от 18 до 70 лет'
  ),
  claimAmount: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .regex(/^[0-9]+(\.[0-9]+)?$/, 'Должно быть числом')
    .refine((value) => parseFloat(value) > 0, {
      message: 'Должно быть положительным числом',
    })
    .refine((value) => value.length <= 13, {
      message: 'Максимальная длина 13 символов',
    }),
  descriptionOfDamage: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .max(2000, 'Максимальная длина 2000 символов'),
  dateOfAccident: z.date({ required_error: 'Необходимо заполнить форму' }),
  documentType: z.enum(['PHOTOGRAPH', 'INSPECTION_REPORT', 'OTHER'], {
    errorMap: () => ({ message: 'Невалидный тип' }),
  }),
  documentName: z.string({ required_error: 'Необходимо заполнить форму' }),
  documentUrl: z.string({ required_error: 'Необходимо заполнить форму' }),
});
