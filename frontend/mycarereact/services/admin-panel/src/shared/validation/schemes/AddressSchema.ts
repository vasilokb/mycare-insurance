import z from 'zod';
import { FormErrorMap } from '../errorMap';
import { addressCommonOptionalSchema, addressCommonSchema } from './fieldSchemas';

export const AddressSchema = z.object({
  region: addressCommonSchema,
  city: addressCommonSchema,
  district: addressCommonOptionalSchema,
  street: addressCommonSchema,
  house: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/\d/, 'Разрешен ввод цифр'),
  porch: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/^[0-9]{1,3}[А-Яа-я]?$/, 'Разрешен ввод кириллицы и цифр')
    .optional(),
  apartment: z
    .string({ errorMap: FormErrorMap })
    .min(1)
    .max(4, 'Количество символов превышает допустимое')
    .regex(/^[0-9]{1,3}[А-Яа-я]?$/, 'Разрешен ввод кириллицы и цифр')
    .optional(),
});
