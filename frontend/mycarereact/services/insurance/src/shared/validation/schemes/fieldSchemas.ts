import z from 'zod';
import { FormErrorMap } from '../errorMap';

export const nameSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Количество символов превышает допустимое')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела');

export const middleNameSchema = z
  .string()
  .max(40, 'Количество символов превышает допустимое')
  .regex(/^[А-ЯЁа-яё]*$/, 'Разрешен ввод кириллицы, тире и пробела')
  .optional();

export const addressCommonSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Количество символов превышает допустимое')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+([- ][А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела');

export const addressCommonOptionalSchema = z
  .string({ errorMap: FormErrorMap })
  .min(1)
  .max(40, 'Количество символов превышает допустимое')
  .regex(/[^-]$/, 'Не может заканчиваться "-"')
  .regex(/^[А-ЯЁа-яё]+([- ][А-ЯЁа-яё]+){0,}$/, 'Разрешен ввод кириллицы, тире и пробела')
  .optional();
