import { z } from 'zod';

const customStringSchema = z
  .string({ required_error: 'Поле обязательно к заполнению' })
  .min(1, 'Минимум - 1 символ')
  .max(40, 'Максимум - 40 символов')
  .regex(
    /^[А-ЯЁ][а-яёА-ЯЁ\s-]*$/,
    'Первый символ должен быть заглавной буквой и допустимы только кириллица, тире и пробелы.'
  )
  .refine(
    (value) => !/(--|\s{2,})/.test(value),
    'Не допускаются подряд два или более тире или пробелов.'
  );

export default customStringSchema;
