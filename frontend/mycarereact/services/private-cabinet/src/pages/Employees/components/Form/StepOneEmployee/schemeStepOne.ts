import { z } from 'zod';
import { isValid, parse, isAfter } from 'date-fns';

const cyrillicRegex = /^[а-яА-ЯёЁ\s-]+$/;
const multipleHyphenOrSpaceRegex = /--|\s\s/;
const startWithCapitalAndEndWithLowercaseRegex = /^(?:[А-ЯЁ][а-яё]*)(?:[\s-][А-ЯЁ][а-яё]*)*[а-яё]$/;

const nameField = z
  .string()
  .min(1, 'Обязательное поле для заполнения')
  .max(40, 'Длина не должна превышать 40 символов')
  .regex(cyrillicRegex, 'Допустимы только буквы кириллицы, тире и пробел')
  .refine(
    (value) => !multipleHyphenOrSpaceRegex.test(value),
    'Недопустимо подряд 2 и более символов тире и/или пробел'
  )
  .refine(
    (value) => startWithCapitalAndEndWithLowercaseRegex.test(value),
    'Каждое слово должно начинаться с заглавной буквы, остальные строчные, последний символ в строке - строчная буква'
  );

const today = new Date();
const minAgeDate = new Date(today.getFullYear() - 18, today.getMonth(), today.getDate());
const earliestAllowedDate = new Date(1900, 0, 1);

export const schemeStepOneEmployee = z.object({
  lastName: nameField,
  firstName: nameField,
  middleName: z.union([nameField, z.literal('')]).optional(),
  dateOfBirth: z
    .preprocess(
      (val) => {
        if (val instanceof Date) return val;
        if (typeof val === 'string') {
          const parsedDate = parse(val, 'dd.MM.yyyy', new Date());
          return isValid(parsedDate) ? parsedDate : null;
        }
        return null;
      },
      z.date({
        required_error: 'Обязательное поле для заполнения',
        invalid_type_error: 'Некорректный формат даты',
      })
    )
    .refine(
      (date) => date.getFullYear() >= earliestAllowedDate.getFullYear(),
      'Дата рождения должна быть не ранее 1900 года'
    )
    .refine((date) => isAfter(minAgeDate, date), 'Возраст должен быть не моложе 18 лет'),
  phone: z
    .string()
    .min(16, 'Укажите номер телефона')
    .max(16, 'Укажите 10 цифр номера телефона после приставки +7')
    .regex(
      /^\+7\(\d{3}\)\s?\d{3}-\d{2}-\d{2}$/,
      'Укажите 10 цифр номера телефона после приставки +7'
    ),
});
