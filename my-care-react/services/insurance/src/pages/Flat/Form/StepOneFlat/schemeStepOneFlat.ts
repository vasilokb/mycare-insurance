import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepOneFlat = z.object({
  cityFlat: z.string({ required_error: 'Необходимо заполнить форму' }),
  squareFlat: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .max(3, 'Максимальная  длина - 4 символа')
    .min(2, 'Минимальная длина - 2 символа')
    .regex(/^\d+$/, 'Только цифры')
    .refine((value) => Number(value) >= 18, 'Площадь не менее 18 м2'),
  priceFlat: z
    .string({
      required_error: 'Необходимо заполнить форму',
    })
    .refine((value) => /^[1-9][0-9]{4,9}$/.test(value), {
      message: 'Допустимые символы: (0-9). Минимум 5, максимум 10. Первый символ не может быть 0.',
    }),
  flatBirth: defaultValidationSchema
    .max(new Date(), 'Максимальный год - текущий')
    .min(new Date(1930, 0, 1), 'Минимальный год - 1930'),
  priceFinishing: z
    .string({
      required_error: 'Необходимо заполнить форму',
    })
    .refine((value) => /^[1-9][0-9]{4,9}$/.test(value), {
      message: 'Допустимые символы: (0-9). Минимум 5, максимум 10. Первый символ не может быть 0.',
    }),
  riskFlat: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .min(1, 'Выберите хотя бы 1 риск'),
  paymentFrequency: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
