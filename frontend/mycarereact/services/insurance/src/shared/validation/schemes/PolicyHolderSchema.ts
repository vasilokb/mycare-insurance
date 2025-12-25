import z from 'zod';
import { FormErrorMap } from '../errorMap';
import { getNYearsAgoDate } from 'shared/utils/Date/dateUtils';
import { middleNameSchema, nameSchema } from './fieldSchemas';

export const PolicyHolderSchema = z.object({
  dateOfBirth: z
    .date({ errorMap: FormErrorMap })
    .min(getNYearsAgoDate(70), 'Максимальный возраст - 70 лет')
    .max(getNYearsAgoDate(18), 'Минимальный возраст - 18 лет'),
  firstName: nameSchema,
  lastName: nameSchema,
  gender: z.string({ errorMap: FormErrorMap }),
  middleName: middleNameSchema,
});
