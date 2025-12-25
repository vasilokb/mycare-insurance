import z from 'zod';
import { ErrorMap } from './errorMap';
import { isAdult } from 'utils/dateUtils';

export const baseNameSchema = z
  .string({ errorMap: ErrorMap })
  .min(1, 'Необходимо к заполнению')
  .regex(/[^-]$/, 'Не может заканчиваться дефисом')
  .regex(/^[^-]/, 'Не может начинаться с дефиса')
  .regex(/^[^-]+(-[^-]+){0,}$/, 'Нельзя использовать более одного дефиса подряд')
  .regex(/^[А-Яа-я]+([- ][А-Яа-я]+)*$/, 'Используйте только кириллицу, дефис и пробел');

export const addressNumberSchema = z
  .string({ required_error: 'Необходимо к заполнению' })
  .regex(/^[0-9]*$/, 'допустимые символы: (0-9)');
export const addressNameSchema = z
  .string()
  .regex(
    /^[А-Яа-я0-9]+([- ][А-Яа-я0-9]+)*$/,
    'Допустимые символы: кириллица, цифры, дефис и пробел'
  )
  .max(50, 'Максимальная длина 50 символов');
export const nameSchema = baseNameSchema
  .max(40, 'Максимальная длина 40 символов')
  .regex(/^[А-Я]/, 'Должно начинаться с заглавной буквы')
  .regex(
    /^[А-Я]{1}[а-я]*(-[А-Я]?[а-я]*)*$/,
    'Нельзя использовать более одной прописной буквы подряд'
  );

export const numberSchema = z
  .string({ required_error: 'Необходимо к заполнению' })
  .regex(/^[0-9]*$/, 'допустимые символы: (0-9)');

export const documentSeries = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(/^\d{4}$/, 'Некорректное значение. Допустимо 4 цифр');
export const documentNumber = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(/^\d{6}$/, 'Некорректное значение. Допустимо 6 цифр');

export const issuedBy = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(/^[а-яА-Я\d\.\- ]{1,100}$/, 'Некорректный ввод');

export const baseDateSchema = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(/^[0-3]\d\.[0-1]\d\.\d{4}$/, 'Некорректная дата');

export const birthDate = baseDateSchema.refine((value) => isAdult(value));

export const addressField = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(
    /^[а-яА-Я\d\-., ]{1,50}$/,
    'Некорректный ввод. Допустимые символы кириллицы (а-яА-Я), (0-9), тире и пробел'
  );

export const phoneSchema = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(/^\+7\(\d{3}\)\d{3}-\d{2}-\d{2}$/, 'Некорректное значение. Допустимо 11 цифр');

export const emailSchema = z
  .string({ message: 'Необходимо к заполнению' })
  .max(127, 'Количество символов больше 127')
  .email('Некорректное значение')
  .regex(/\@[a-z]{2,63}\./i, 'Доменная часть не должна превышать 63 символов');
