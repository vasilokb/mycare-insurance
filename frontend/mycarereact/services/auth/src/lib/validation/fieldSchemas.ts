import z from 'zod';
import { AuthErrorMap } from './errorMap';

export const passwordSchema = z
  .string({ errorMap: AuthErrorMap })
  .regex(/^[a-zA-Z\d#?!@$%^&)(*-_]{8,50}$/)
  .min(8, 'Пароль должен состоять минимум из 8 символов')
  .regex(/[a-z]+/, 'Пароль должен содержать строчную букву латиницы')
  .regex(/[A-Z]+/, 'Пароль Должен содержать прописную букву латиницы')
  .regex(/[#?!@$%)(&*\-_]+/, 'Пароль должен содержать один из специальных символов: "#?!@$%&)(*-_"')
  .regex(/\d+/, 'Пароль должен содержать цифру');

export const nameSchema = z
  .string({ errorMap: AuthErrorMap })
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите значение.')
  .max(40, 'Не может быть длиннее 40 символов')
  .regex(/[^-]$/, 'Не может заканчиваться дефисом')
  .regex(/^[^ ]* ?$/, 'Допустим только один пробел в конце')
  .regex(/^[^-]/, 'Не может начинаться с дефиса')
  .regex(/^[^-]+(-[^-]+){0,}$/, 'Нельзя использовать более одного дефиса подряд')
  .regex(/^[А-Яа-я]+([- ][А-Яа-я]+)*\s?$/, 'Используйте только кириллицу, дефис и пробел')
  .regex(/^[А-Я]/, 'Должно начинаться с заглавной буквы')
  .regex(
    /^[А-Я]{1}[а-я]*([- ][А-Я]?[а-я]*)*$/,
    'Нельзя использовать более одной прописной буквы подряд'
  );

export const emailSchema = z
  .string({ required_error: 'Введите адрес электронной почты' })
  .email('Некорректный адрес электронной почты')
  .refine(
    (value) => {
      const [localPart] = value.split('@');
      return !!localPart && localPart.length >= 2 && localPart.length <= 64;
    },
    {
      message: 'Имя (часть до "@") должно содержать от 2 до 64 символов',
    }
  )
  .refine(
    (value) => {
      const [localPart] = value.split('@');
      return (
        /^[a-zA-Z0-9]/.test(localPart) &&
        /[a-zA-Z0-9]$/.test(localPart) &&
        /^[a-zA-Z0-9][a-zA-Z0-9._-]*[a-zA-Z0-9]$/.test(localPart)
      );
    },
    {
      message: 'Первым и последним символом может быть буква [a-z, A-Z] или цифра [0-9]',
    }
  )
  .refine(
    (value) => {
      const [, domainPart] = value.split('@');
      return !!domainPart && domainPart.length >= 2 && domainPart.length <= 63;
    },
    {
      message: 'Домен (часть после "@") должен содержать от 2 до 63 символов',
    }
  );
