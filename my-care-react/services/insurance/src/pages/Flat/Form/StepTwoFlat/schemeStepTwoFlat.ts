import { DocumentSchema } from 'pages/Travel/AutoPage/validator/DocumentSchema';
import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepTwoFlat = z
  .object({
    firstName: z
      .string({ required_error: 'Необходимо заполнить форму' })
      .min(2, 'Минимальная длина - 2 символа')
      .max(40, 'Максимальная  длина - 40 символа')
      .regex(
        /^(?!.*[-\s]{2})([А-ЯЁ][а-яёа-яЁ\s-]*)$/,
        'Строка должна начинаться с заглавной буквы, содержать только кириллицу, тире и пробелы, и не иметь подряд два и более тире или пробела.'
      ),
    lastName: z
      .string({ required_error: 'Необходимо заполнить форму' })
      .min(2, 'Минимальная длина - 2 символа')
      .max(40, 'Максимальная  длина - 40 символа')
      .regex(
        /^(?!.*[-\s]{2})([А-ЯЁ][а-яёа-яЁ\s-]*)$/,
        'Строка должна начинаться с заглавной буквы, содержать только кириллицу, тире и пробелы, и не иметь подряд два и более тире или пробела.'
      ),
    middleName: z
      .string()
      .min(2, 'Минимальная длина - 2 символа')
      .max(40, 'Максимальная  длина - 40 символа')
      .regex(
        /^(?!.*[-\s]{2})([А-ЯЁ][а-яёа-яЁ\s-]*)$/,
        'Строка должна начинаться с заглавной буквы, содержать только кириллицу, тире и пробелы, и не иметь подряд два и более тире или пробела.'
      )
      .optional(),
    dateOfBirth: z
      .date({ required_error: 'Необходимо заполнить форму' })
      .refine((date) => date.getFullYear() >= 1900, 'Неккоректная дата'),

    email: z
      .string({ required_error: 'Необходимо заполнить форму' })
      .min(2, 'Минимальная длина - 2 символа')
      .max(64, 'Максимальная  длина - 64 символа')
      .email('Это не валидный email'),
    phoneNumber: z.string({ required_error: 'Необходимо заполнить форму' }),

    country: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[А-ЯЁ][а-яё0-9 -]{0,49}$/.test(value);
        },
        {
          message:
            'Строка должна начинаться с заглавной буквы и содержать только кириллические буквы, цифры, пробелы и тире (1-50 символов).',
        }
      ),
    region: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[А-ЯЁ][а-яё0-9 -]{0,49}$/.test(value);
        },
        {
          message:
            'Строка должна начинаться с заглавной буквы и содержать только кириллические буквы, цифры, пробелы и тире (1-50 символов).',
        }
      ),
    city: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[А-ЯЁ][а-яё0-9 -]{0,49}$/.test(value);
        },
        {
          message:
            'Строка должна начинаться с заглавной буквы и содержать только кириллические буквы, цифры, пробелы и тире (1-50 символов).',
        }
      ),
    district: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[А-ЯЁ][а-яё0-9 -]{0,49}$/.test(value);
        },
        {
          message:
            'Строка должна начинаться с заглавной буквы и содержать только кириллические буквы, цифры, пробелы и тире (1-50 символов).',
        }
      ),
    street: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[А-ЯЁ][а-яё0-9 -]{0,49}$/.test(value);
        },
        {
          message:
            'Строка должна начинаться с заглавной буквы и содержать только кириллические буквы, цифры, пробелы и тире (1-50 символов).',
        }
      ),
    houseNumber: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .refine((value) => /^[1-9][0-9]{1,4}$/.test(value), {
        message: 'Допустимые символы: (0-9). Минимум 2, максимум 5. Первый символ не может быть 0.',
      }),
    buildNumber: z
      .string({
        required_error: 'Необходимо заполнить форму',
      })
      .optional()
      .refine(
        (value) => {
          if (!value) return true;
          return /^[а-яА-Я0-9]{1,10}$/.test(value);
        },
        {
          message:
            'Допустимые символы: кириллица (а-я, А-Я) и цифры (0-9). Длина от 1 до 10 символов.',
        }
      ),
    apartNumber: z.string({ required_error: 'Необходимо заполнить форму' }),
    agreement: z.boolean({ required_error: 'Необходимо заполнить форму' }),
    insuranceStartDate: z.date({ required_error: 'Необходимо заполнить форму' }),
    insuranceEndDate: z.date({ required_error: 'Необходимо заполнить форму' }),
  })
  .merge(DocumentSchema);
