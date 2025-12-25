import z from 'zod';
import { FormErrorMap } from '../errorMap';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

export const PassportSchema = z.object({
  documentNum: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .min(10, 'Количество символов меньше 10')
    .max(10, 'Количество символов больше 10'),
  nameFacilityIssued: z
    .string({ required_error: 'Пожалуйста, заполните поле' })
    .max(100, 'Количество символов больше 127')
    .regex(/[^-]$/, 'Не может заканчиваться "-"')
    .regex(/^[А-ЯЁа-яё]+([-\s][А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела'),
  dateIssuedDocument: z
    .date({ errorMap: FormErrorMap })
    .min(getNYearsAgoDate(27), 'Некорректная дата')
    .max(new Date(), 'Некорректная дата'),
});
