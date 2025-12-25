import z from 'zod';
import { AuthErrorMap } from './errorMap';

export const passwordSchema = z
  .string({ errorMap: AuthErrorMap })
  .regex(/^[a-zA-Z\d#?!@$%^&*-_]{8,50}$/)
  .min(8, 'Пароль должен состоять минимум из 8 символов')
  .regex(/[a-z]+/, 'Пароль должен содержать строчную букву латиницы')
  .regex(/[A-Z]+/, 'Пароль Должен содержать прописную букву латиницы')
  .regex(/[#?!@$%&*\-_]+/, 'Пароль должен содержать один из специальных символов: "#?!@$%&*-_"')
  .regex(/\d+/, 'Пароль должен содержать цифру');

export const createNameSchema = (fieldType: 'имя' | 'фамилию') =>
  z
    .string({ errorMap: AuthErrorMap })
    .min(1, `Поле обязательно для заполнения. Пожалуйста, введите ${fieldType}.`)
    .regex(
      /^[а-яА-ЯёЁ\s-]+$/,
      `Введите корректн${fieldType === 'имя' ? 'ое' : 'ую'} ${fieldType}, используя кириллицу, пробелы и дефисы.`
    )
    .refine(
      (val) => {
        if (/^-/.test(val)) return false;
        if (/[-\s]$/.test(val)) return false;
        if (/--/.test(val)) return false;
        if (!/^[А-ЯЁ]/.test(val)) return false;
        if (/[А-ЯЁ]{2,}/.test(val)) return false;
        return true;
      },
      {
        message: `Введите корректн${fieldType === 'имя' ? 'ое' : 'ую'} ${fieldType}, используя кириллицу, пробелы и дефисы.`,
      }
    );

export const middleNameSchema = z
  .string({ errorMap: AuthErrorMap })
  .optional()
  .refine(
    (val) => {
      if (!val || val.trim() === '') return true;
      if (!/^[а-яА-ЯёЁ\s-]+$/.test(val)) return false;
      if (/^-/.test(val)) return false;
      if (/[-\s]$/.test(val)) return false;
      if (/--/.test(val)) return false;
      if (!/^[А-ЯЁ]/.test(val)) return false;
      if (/[А-ЯЁ]{2,}/.test(val)) return false;
      return true;
    },
    {
      message: 'Введите корректное отчество, используя кириллицу, пробелы и дефисы.',
    }
  );

export const nameSchema = z.string({ errorMap: AuthErrorMap });

export const emailSchema = z
  .string({ required_error: 'Поле обязательно для заполнения. Пожалуйста, введите почту.' })
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите почту.')
  .max(255)
  .regex(
    /^[a-zA-Z0-9._-]{2,255}@[a-zA-Z0-9]{2,255}\.[a-zA-Z]{2,}$/,
    'Введите почтовый адрес в формате: имя@домен.'
  )
  .refine(
    (email) => {
      const [localPart, domainPart] = email.split('@');
      return (
        localPart.length > 0 &&
        domainPart &&
        domainPart.includes('.') &&
        domainPart.indexOf('.') !== 0 &&
        domainPart.indexOf('.') !== domainPart.length - 1 &&
        !domainPart.includes('..')
      );
    },
    {
      message: 'Некорректный адрес электронной почты.',
    }
  );

export const addressSchema = z
  .string({ message: 'Необходимо к заполнению' })
  .regex(
    /^[а-яА-Я\d\-., ]{1,50}$/,
    'Некорректный ввод. Допустимые символы кириллицы (а-яА-Я), (0-9), тире и пробел'
  )
  .max(100, 'Не может быть длинее 100 символов');

export const phoneSchema = z
  .string({ errorMap: AuthErrorMap })
  .min(
    10,
    'Неверный формат номера. Введите ровно 10 цифр без пробелов и символов: только цифры от 0 до 9.'
  )
  .nonempty('Поле обязательно для заполнения. Пожалуйста, введите значение.')
  .refine((value) => value.replace(/\D/g, '').length === 11, {
    message:
      'Неверный формат номера. Введите ровно 10 цифр без пробелов и символов: только цифры от 0 до 9.',
  });
