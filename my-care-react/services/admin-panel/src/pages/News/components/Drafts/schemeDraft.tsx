import { z } from 'zod';
export const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Необходимо заполнить дату',
    };
  },
});
export const schemeDraft = z.object({
  title: z.string({ required_error: 'Назовите новость' }),
  text: z.string({ required_error: 'Напиши текст новости' }),
  publication_datetime: defaultValidationSchema,
});
