import z from 'zod';
import { birthDate, nameSchema } from './fieldSchemas';
import { checkIssuedDate } from 'utils/dateUtils';
import { ErrorMap } from './errorMap';
import { DocumentSchema } from './commonFormSchemas';

export const ProfileFormSchema = z
  .object(
    {
      firstName: nameSchema,
      lastName: nameSchema,
      middleName: nameSchema.optional(),
      birthDate,
    },
    { errorMap: ErrorMap }
  )
  .merge(DocumentSchema)
  .refine(({ birthDate, issuedDate }) => checkIssuedDate(birthDate, issuedDate), {
    path: ['issuedDate'],
    message: 'Некорректная дата',
  });
