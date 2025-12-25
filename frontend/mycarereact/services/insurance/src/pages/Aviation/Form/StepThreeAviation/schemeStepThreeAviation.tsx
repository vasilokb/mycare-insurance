import { z } from 'zod';
const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});
export const schemeStepThreeAviation = z.object({
  registrationNumber: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .regex(/^[a-zA-Z\s-\d]*$/, 'Строка может содержать только латиницу, цифры, тире и пробелы')
    .min(8, 'Необходимо заполнить форму минимум 8 символов')
    .max(8, 'Строка не должна превышать 8 символов')
    .regex(
      /^[A-Z]{2}-[0-9A-Z]{5}$/,
      'Номерной знак должен соответствовать формату XX-XXXXX, где XX — латинские буквы, а XXXXX — цифры или латиница (например, AB-12345, CD-ABCDE)'
    ),
  operatorName: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .regex(/^[a-zA-Z\ а-яА-Я]*$/, 'Строка может содержать только латиницу и кириллицу')
    .min(1, 'Пожалуйста, заполните поле'),
  certificateNumber: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .regex(/^[A-Z0-9]+$/, 'Строка может содержать только заглавные буквы латиницы и цифры')
    .min(5, 'Необходимо заполнить форму минимум 5 символов')
    .max(10, 'Строка не должна превышать 10 символов')
    .regex(
      /^[A-Z]{2}[0-9]{3,8}$/,
      'Номер должен соответствовать формату CAXXX..., где СА - латинские буквы, а XXX... — цифры (например, RA900, СА901556 и т.д.)'
    ),
  certificateValidity: defaultValidationSchema,
});
