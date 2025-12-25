import z from 'zod';
import { DMSFormErrorMap } from './errorMap';

export const DMSnameSchema = z
  .string({ errorMap: DMSFormErrorMap })
  .min(1)
  .max(40, 'Количество символов превышает допустимое')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела');
