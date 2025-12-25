import z from 'zod';
import { FormErrorMap } from 'pages/FinancialRisks/ApplicationFilling/validation/errorMap';
import { getDateNDaysAfterDate } from 'shared/utils/Date/dateUtils';

export const BasicDocumentShema = z.object({
  typeDocument: z.string({ errorMap: FormErrorMap }),
  numberDocument: z
    .string({ required_error: 'Поле обязательно к заполнению' })
    .min(1, 'Минимальная длина - 1 символ')
    .max(50, 'Не может быть длинее 50 символов')
    .regex(/^[А-ЯЁа-яё]+(-[А-ЯЁа-яё\s-]+){0,}$/, 'Используйте только кирилицу'),
  startDateDocument: z.date({ errorMap: FormErrorMap }).min(new Date(), 'Не позднее текущей даты'),
  endDateDocument: z
    .date({ errorMap: FormErrorMap })
    .min(getDateNDaysAfterDate(new Date(), 30), ' не ранее чем текущая дата+1 месяц'),
});
