import { z } from 'zod';

import { emailSchema, passwordSchema } from './fieldSchemas';

const checkLoginValue = (value: string): boolean => {
  if ((value?.length ?? 0) === 0) return false;
  if (value?.substring(0, 1) === '+') {
    return /^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/.test(value);
  }
  return emailSchema.safeParse(value).success;
};

const checkLoginError = (value: string) => ({
  message:
    (value?.length ?? 0) === 0
      ? 'Поле не заполнено'
      : value?.substring(0, 1) === '+'
        ? 'Введите валидный номер телефона'
        : 'Введите валидный адрес электронной почты',
});

export const LogInSchema = z.object({
  login: z.custom(checkLoginValue, checkLoginError),
  password: z.string(),
});

export const ResetPasswordSchema = z.object({
  login: z.custom(checkLoginValue, checkLoginError),
});
