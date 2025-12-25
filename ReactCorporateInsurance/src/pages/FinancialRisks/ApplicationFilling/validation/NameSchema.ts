import z from 'zod';
import { FormErrorMap } from './errorMap';

export const nameSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Не может быть длинее 40 символов')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу');
