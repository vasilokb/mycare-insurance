import { z } from 'zod';

import { emailSchema, nameSchema, passwordSchema } from './fieldSchemas';
import { AuthErrorMap } from './errorMap';
import { getAdultDate } from 'lib/utils';

export const SignUpUserInfoSchema = z.object({
  firstName: nameSchema,
  lastName: nameSchema,
  middleName: z.union([nameSchema, z.literal('')]).optional(),
  phoneNumber: z
    .string({ errorMap: AuthErrorMap })
    .regex(/^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/, 'Некорректный номер телефона'),
  dateOfBirth: z
    .date({ errorMap: AuthErrorMap })
    .max(getAdultDate(), 'Вы должны быть старше 18 лет'),
  email: emailSchema,
  gender: z.string({ errorMap: AuthErrorMap }),
});

export const SignUpCredentialsSchema = z.object({
  email: emailSchema,
  password: passwordSchema,
  repeatPassword: z.string({ errorMap: AuthErrorMap }),
  personal_agreement: z.boolean({ errorMap: AuthErrorMap }).refine((isAgreement) => isAgreement, {
    message: 'Необходимо дать согласие на обработку данных',
  }),
  subscribe_agreement: z.boolean({ errorMap: AuthErrorMap }),
  agreement: z.boolean({ errorMap: AuthErrorMap }),
});

export const SignUpLegalSchema = z.object({
  companyName: nameSchema,
  inn: z.string({ errorMap: AuthErrorMap }).regex(/^\d{12}$/, 'ИНН должен состоять из 12 цифр'),
});

export const SignUpConfirmationSchema = z.object({
  phoneCode: z
    .string({ required_error: 'Поле не заполнено' })
    .min(4, 'Должны быть минимум 4 цифры')
    .max(6, 'Должны быть не больше 6 цифр'),
});

export const SignUpSchema = SignUpCredentialsSchema.merge(SignUpUserInfoSchema)
  .merge(SignUpCredentialsSchema)
  .merge(SignUpLegalSchema)
  .merge(SignUpConfirmationSchema);

export const SignUpCheckCredentialsSchema = SignUpCredentialsSchema.refine(
  (value) => value.password === value.repeatPassword,
  {
    message: 'Пароли не совпадают',
    path: ['repeatPassword'],
  }
).refine((value) => value.password !== value.email, {
  message: 'Пароль не соответствует требованиям безопасности',
  path: ['password'],
});
