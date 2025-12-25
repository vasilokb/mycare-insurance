import z from 'zod';
import { FormErrorMap } from '../errorMap';
import { addressCommonOptionalSchema, addressCommonSchema } from './fieldSchemas';

export const AddressSchema = z.object({
  country: addressCommonSchema.optional(),
  region: addressCommonSchema,
  city: addressCommonSchema,
  district: addressCommonOptionalSchema,
  street: addressCommonSchema,
  houseNumber: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/\d/, 'Разрешен ввод цифр'),
  buildNumber: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/^[0-9]{0,3}[А-ЯЁа-яё]?$/, 'Разрешен ввод кириллицы и цифр')
    .optional(),
  apartNumber: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/^[0-9]{1,3}[А-ЯЁа-яё]?$/, 'Разрешен ввод кириллицы и цифр')
    .optional(),
});
