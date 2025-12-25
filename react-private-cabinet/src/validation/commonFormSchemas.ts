import z from 'zod';
import { DocumentErrorMap } from './errorMap';
import {
  baseDateSchema,
  documentNumber,
  documentSeries,
  emailSchema,
  issuedBy,
  phoneSchema,
} from './fieldSchemas';

export const DocumentSchema = z.object(
  {
    documentSeries,
    documentNumber,
    issuedBy,
    issuedDate: baseDateSchema,
    expirationDate: baseDateSchema,
  },
  {
    errorMap: DocumentErrorMap,
  }
);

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

export const ContactsSchema = z.object({
  email: emailSchema,
  phones: z.array(PhoneNumberSchema),
});
