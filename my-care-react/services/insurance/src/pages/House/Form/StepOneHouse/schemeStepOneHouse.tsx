import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepOneHouse = z.object({
  dateOfBirth: defaultValidationSchema.refine(
    (value) => value <= getNYearsAgoDate(18) && value >= getNYearsAgoDate(70),
    'Допустимый возраст от 18 до 70 лет'
  ),
  cityFlat: z.string({ required_error: 'Необходимо заполнить форму' }),
  flatBirth: defaultValidationSchema
    .max(new Date(), 'Максимальный год - текущий')
    .min(new Date(1950, 0, 1), 'Минимальный год - 1950'),
  walls: z.string({ required_error: 'Необходимо заполнить форму' }),
  location: z.string({ required_error: 'Необходимо заполнить форму' }),
  buildingMaterial: z.string({ required_error: 'Необходимо заполнить форму' }),
  oldBuilding: z.string({ required_error: 'Необходимо заполнить форму' }),
  program: z.string({ required_error: 'Необходимо заполнить форму' }),
  paymentFrequency: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
