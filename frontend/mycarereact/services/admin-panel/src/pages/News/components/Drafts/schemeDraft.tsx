import { z } from 'zod';
import { isBefore, endOfDay } from 'date-fns';

export const MAX_FILE_SIZE: number = 10 * 1024 * 1024;
export const ALLOWED_FILE_TYPES: string[] = [
  'image/webp',
  'image/jpeg',
  'image/png',
  'application/msword',
  'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
  'application/pdf',
  'text/plain',
];

export const defaultValidationSchema = z
  .date({
    required_error: 'Необходимо заполнить дату',
    invalid_type_error: 'Некорректная дата',
  })
  .refine((date: Date) => isBefore(date, endOfDay(new Date())), {
    message: 'Дата не может быть в будущем',
  });

export const schemeDraft = z.object({
  title: z
    .string({ required_error: 'Пожалуйста, заполните необходимые поля' })
    .min(6, { message: 'Недостаточное количество символов' })
    .max(100, { message: 'Количество символов больше 100' })
    .regex(/^[а-яА-Яa-zA-Z0-9?!@$%*\-.,\s]+$/, {
      message: 'Допустимы только буквы (а-яА-Я, a-zA-Z), цифры (0-9) и символы ?!@$%*-., пробел',
    })
    .refine((val: string) => val.trim().length >= 6, {
      message: 'Недостаточное количество символов (после удаления пробелов)',
    }),
  text: z
    .string({ required_error: 'Пожалуйста, заполните необходимые поля' })
    .min(6, { message: 'Недостаточное количество символов' })
    .max(2000, { message: 'Количество символов больше 2000' })
    .regex(/^[а-яА-Яa-zA-Z0-9?!@$%*\-.,\s]+$/, {
      message: 'Допустимы только буквы (а-яА-Яa-zA-Z), цифры (0-9) и символы ?!@$%*-., пробел',
    })
    .refine((val: string) => val.trim().length >= 6, {
      message: 'Недостаточное количество символов (после удаления пробелов)',
    }),
  publication_datetime: defaultValidationSchema,
  file: z
    .union([z.instanceof(File), z.string(), z.null()])
    .nullable()
    .optional()
    .refine(
      (file: string | File) => {
        if (!file || typeof file === 'string') return true;
        if (file instanceof File && file.size > MAX_FILE_SIZE) {
          return false;
        }
        return true;
      },
      {
        message: 'Размер файла больше допустимого',
      }
    )
    .refine(
      (file: string | File) => {
        if (!file || typeof file === 'string') return true;
        if (file instanceof File && !ALLOWED_FILE_TYPES.includes(file.type)) {
          return false;
        }
        return true;
      },
      {
        message: `Допустимые форматы: ${ALLOWED_FILE_TYPES.map((type: string) => {
          if (type.includes('/')) {
            const parts = type.split('/');
            if (parts[0] === 'image') {
              return parts[1].toUpperCase();
            } else if (parts[0] === 'application' || parts[0] === 'text') {
              if (type.includes('msword')) return 'DOC';
              if (type.includes('wordprocessingml')) return 'DOCX';
              return parts[1].toUpperCase();
            }
          }
          return type.toUpperCase();
        }).join(', ')}.`,
      }
    ),
});
