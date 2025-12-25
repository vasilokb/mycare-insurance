import { z } from 'zod';

import {
  AuthErrorMap,
  DocumentErrorMap,
  emailSchema,
  createNameSchema,
  middleNameSchema,
  phoneSchema,
} from '../../shared/validation';
import { getAdjustedDate } from '../../shared/utils/dateUtils';

const docErrorMap = { errorMap: DocumentErrorMap };

export const UserInfoSchema = z.object({
  firstName: createNameSchema('имя'),
  lastName: createNameSchema('фамилию'),
  middleName: middleNameSchema,
  phoneNumber: z
    .string({ errorMap: AuthErrorMap })
    .regex(/^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/, 'Некорректный номер телефона'),
  dateOfBirth: z
    .date({ errorMap: AuthErrorMap })
    .min(new Date('1910-01-01'), 'Введите или выберите корректную дату рождения.')
    .max(getAdjustedDate(-18), 'Вы должны быть старше 18 лет'),
  email: z.string({ errorMap: AuthErrorMap }),
  gender: z.string({ errorMap: AuthErrorMap }),
});

export const UserDocumentSchema = z.object({
  documentSeries: z
    .string(docErrorMap)
    .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите серию паспорта.')
    .length(4, 'Введите серию паспорта из 4 символов, используя цифры от 0 до 9.')
    .regex(/^\d{4}$/, 'Введите серию паспорта из 4 символов, используя цифры от 0 до 9.'),
  documentNumber: z
    .string(docErrorMap)
    .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите номер паспорта.')
    .length(6, 'Введите номер паспорта из 6 символов, используя цифры от 0 до 9.')
    .regex(/^\d{6}$/, 'Введите номер паспорта из 6 символов, используя цифры от 0 до 9.'),
  issuedBy: z
    .string(docErrorMap)
    .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите значение.')
    .regex(
      /^[а-яА-Я\d\.\- ]{1,100}$/,
      'Введите наименование организации до 100 символов, используя кириллицу, пробелы и цифры.'
    ),
  issuedDate: z
    .date(docErrorMap)
    .min(new Date('1991-01-01'), 'Выберите или введите корректную дату выдачи.'),
  expirationDate: z.date(docErrorMap),
});

export const UserContactsSchema = z.object({
  email: emailSchema,
  phone: phoneSchema,
});

const addressSchemaType = z.object({
  country: z.string().nonempty('Поле обязательно для заполнения. Пожалуйста, введите значение.'),
  district: z.string().nonempty('Поле обязательно для заполнения. Пожалуйста, введите значение.'),
  city: z.string().nonempty('Поле обязательно для заполнения. Пожалуйста, введите значение.'),
  street: z.string().optional(),
  house: z.string().optional(),
  porch: z.string().optional(),
  apartment: z.string().optional(),
});

export const UserAddressSchema = z.object({
  addressPost: addressSchemaType,
  addressRegistration: addressSchemaType,
});
