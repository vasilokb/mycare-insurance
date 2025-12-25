import z from 'zod';
import { FormErrorMap } from 'pages/FinancialRisks/ApplicationFilling/validation/errorMap';

export const DocumentRepresentativeCompanySchema = z.object({
  seriesPassport: z
    .string({ required_error: 'Пожалуйста, заполните поле' })
    .min(4, 'Длина 4 символа')
    .max(4, 'Длина 4 символа')
    .regex(/^\d{0,4}$/, 'допустимые символы (0-9)'),
  numberPassport: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .min(6, 'Количество символов меньше 6')
    .max(6, 'Количество символов больше 6')
    .regex(/^\d{0,6}$/, 'допустимые символы (0-9)'),
  nameFacilityIssued: z
    .string({ required_error: 'Пожалуйста, заполните поле' })
    .max(100, 'Количество символов больше 127')
    .regex(/[^-]$/, 'Не может заканчиваться "-"')
    .regex(/^[А-ЯЁа-яё]+([-\s][А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела'),
  dateOfBirthIssued: z.date({ errorMap: FormErrorMap }),
  dateIssuedDocument: z.date({ errorMap: FormErrorMap }),
});
