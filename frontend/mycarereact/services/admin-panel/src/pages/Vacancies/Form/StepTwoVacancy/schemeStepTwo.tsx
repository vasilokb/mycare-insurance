import { z } from 'zod';

const defaultSchema = z
  .string()
  .min(1, { message: 'Поле не может быть пустым' })
  .max(255, { message: 'Длина текста не должна превышать 255 символов' })
  .regex(/^[а-яА-Яa-zA-Z0-9\s\-\s.,()№""«»]*$/, {
    message:
      'Поле должно содержать значения в формате а-яА-Я или a-zA-Z или 0-9, а также разрешается вводить пробелы, тире, кавычки ("" и «»), точки, запятые, скобки, и знак №.',
  });

export const schemeStepTwoVacancy = z.object({
  education: defaultSchema,
  experience: defaultSchema,
  skills: defaultSchema,
});
