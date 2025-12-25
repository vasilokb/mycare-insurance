import z from 'zod';
import { FormErrorMap } from '../errorMap';

export const nameSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Не может быть длинее 40 символов')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу');

export const middleNameSchema = z
  .string()
  .max(40, 'Не может быть длинее 40 символов')
  .regex(/^[А-ЯЁа-яё]*$/, 'Используйте только кирилицу')
  .optional();

export const addressCommonSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Не может быть длинее 40 символов')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+([- ][А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу');

export const addressCommonOptionalSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Не может быть длинее 40 символов')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+([- ][А-ЯЁа-яё]+){0,}$/, 'Используйте только кирилицу')
  .optional();
