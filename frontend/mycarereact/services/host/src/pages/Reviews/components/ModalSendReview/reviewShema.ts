import z from 'zod';
import { hasProfanity, hasRussianProfanity } from 'features/content-moderation/lib/profanityFilter';
import {
  hasRepeatingChars,
  hasMinimumWords,
  hasTooManyCaps,
} from 'features/content-moderation/lib/validationTextarea';

export const reviewShema = z.object({
  comment: z
    .string()
    .min(10, { message: 'Минимум 10 символов' })
    .max(500, { message: 'Максимум 500 символов' })
    .refine((text) => !hasProfanity(text) && !hasRussianProfanity(text), {
      message: 'Пожалуйста, избегайте ненормативной лексики',
    })
    .refine((text) => !hasRepeatingChars(text), { message: 'Обнаружены повторяющиеся символы' })
    .refine((text) => !hasTooManyCaps(text), { message: 'Не пишите весь текст заглавными буквами' })
    .refine((text) => hasMinimumWords(text), { message: 'Минимум 3 слова' }),
  rating: z.number().min(1).max(5),
});
