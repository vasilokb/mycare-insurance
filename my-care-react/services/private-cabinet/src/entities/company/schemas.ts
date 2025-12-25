import { nameSchema } from 'shared/validation';
import { z } from 'zod';

export const BasisDocumentSchema = z.object({
  basisType: z.enum(['proxy', 'chart'], { required_error: 'Необходимо к заполнению' }),
  basisNumber: z.string({ required_error: 'Необходимо к заполнению' }),
  basisStartDate: z.date({ required_error: 'Необходимо к заполнению' }),
  basisEndDate: z.date({ required_error: 'Необходимо к заполнению' }),
});

const addressNameSchema = z
  .string({ required_error: 'Необходимо к заполнению' })
  .regex(
    /^[А-Яа-я0-9]+([- ][А-Яа-я0-9]+)*$/,
    'Допустимые символы: кириллица, цифры, дефис и пробел'
  )
  .max(50, 'Максимальная длина 50 символов');

const addressNumberSchema = z
  .string({ required_error: 'Необходимо к заполнению' })
  .regex(/^[0-9]*$/, 'допустимые символы: (0-9)')
  .max(50, 'Максимальная длина 50 символов');

const numberSchema = z
  .string({ required_error: 'Необходимо к заполнению' })
  .regex(/^[0-9]*$/, 'допустимые символы: (0-9)');

// export

export const CompanyAddressSchema = z.object({
  country: addressNameSchema,
  region: addressNameSchema,
  district: addressNameSchema,
  city: addressNameSchema,
  street: addressNameSchema,
  house: addressNumberSchema,
  entrance: addressNumberSchema,
  office: addressNumberSchema,
});

export const CompanyInfoSchema = z.object({
  fullName: nameSchema.max(255, 'Максимальная длина 255 символов'),
  shortName: nameSchema.max(255, 'Максимальная длина 255 символов').optional(),
  INN: numberSchema.length(12, 'Должно быть 12 цифр'),
  OGRN: numberSchema.length(13, 'Должно быть 13 цифр'),
  KPP: numberSchema.length(9, 'Должно быть 9 цифр'),
  bank: nameSchema.max(100, 'Максимальная длина 100 символов'),
  accountNumber: numberSchema.length(20, 'Должно быть 20 цифр'),
});
