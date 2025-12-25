import {
  addressNameSchema,
  addressNumberSchema,
  baseDateSchema,
  baseNameSchema,
  birthDate,
  nameSchema,
  numberSchema,
  addressField,
} from 'validation/fieldSchemas';
import z from 'zod';

export const LegalPersonalSchema = z.object({
  firstName: nameSchema,
  lastName: nameSchema,
  middleName: nameSchema.optional(),
  birthDate: birthDate,
  role: z.string({ required_error: 'Необходимо к заполнению' }),
});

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

export const CompanySchema = z
  .object({
    fullName: baseNameSchema.max(255, 'Максимальная длина 255 символов'),
    shortName: baseNameSchema.max(255, 'Максимальная длина 255 символов').optional(),
    INN: numberSchema.length(12, 'Должно быть 12 цифр'),
    OGRN: numberSchema.length(13, 'Должно быть 13 цифр'),
    KPP: numberSchema.length(9, 'Должно быть 9 цифр'),
    bank: baseNameSchema.max(100, 'Максимальная длина 100 символов'),
    accountNumber: numberSchema.length(20, 'Должно быть 20 цифр'),
  })
  .merge(CompanyAddressSchema);

export const BasisSchema = z.object({
  basisType: z.enum(['proxy', 'chart'], { required_error: 'Необходимо к заполнению' }),
  basisNumber: z.string({ required_error: 'Необходимо к заполнению' }),
  basisStartDate: baseDateSchema,
  basisEndDate: baseDateSchema,
});

export const UserAddressSchema = z.object({
  addressRegister: addressField,
  addressLiving: addressField,
});

export const UserPersonalSchema = z.object({
  firstName: nameSchema,
  lastName: nameSchema,
  middleName: nameSchema.optional(),
  birthDate: birthDate,
});
