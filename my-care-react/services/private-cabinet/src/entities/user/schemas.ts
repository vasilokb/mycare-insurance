import { z } from 'zod';

import {
  addressSchema,
  AuthErrorMap,
  DocumentErrorMap,
  emailSchema,
  nameSchema,
  phoneSchema,
} from 'shared/validation';
import { getAdjustedDate } from 'shared/utils/dateUtils';

const docErrorMap = { errorMap: DocumentErrorMap };

export const UserInfoSchema = z.object({
  firstName: nameSchema,
  lastName: nameSchema,
  middleName: nameSchema.optional(),
  phoneNumber: z
    .string({ errorMap: AuthErrorMap })
    .regex(/^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/, 'Некорректный номер телефона'),
  dateOfBirth: z
    .date({ errorMap: AuthErrorMap })
    .max(getAdjustedDate(-18), 'Вы должны быть старше 18 лет'),
  email: z.string({ errorMap: AuthErrorMap }),
  gender: z.string({ errorMap: AuthErrorMap }),
  position: nameSchema,
});

export const UserDocumentSchema = z.object({
  documentSeries: z.string(docErrorMap).regex(/^\d{4}$/, 'Некорректное значение. Допустимо 4 цифр'),
  documentNumber: z.string(docErrorMap).regex(/^\d{6}$/, 'Некорректное значение. Допустимо 6 цифр'),
  issuedBy: z.string(docErrorMap).regex(/^[а-яА-Я\d\.\- ]{1,100}$/, 'Некорректный ввод'),
  issuedDate: z.date(docErrorMap),
  expirationDate: z.date(docErrorMap),
});

export enum TypePhone {
  fax = 'Факс',
  mob = 'Мобильный',
  home = 'Домашний',
  work = 'Рабочий',
}
export const PhoneNumberSchema = z.object({
  phone: phoneSchema,
  type: z.custom<string>((val) =>
    (Object.keys(TypePhone) as [keyof typeof TypePhone]).includes(val)
  ),
});

export const UserContactsSchema = z.object({
  email: emailSchema,
  phones: z.array(PhoneNumberSchema),
});

export const UserAddressSchema = z.object({
  addressRegister: addressSchema,
  addressLiving: addressSchema,
});
