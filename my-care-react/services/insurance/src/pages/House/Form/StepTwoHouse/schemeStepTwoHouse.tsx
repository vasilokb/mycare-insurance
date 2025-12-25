import { HouseSchema } from 'pages/House/validator/HouseSchema';
import { DocumentSchema } from 'pages/Travel/AutoPage/validator/DocumentSchema';
import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepTwoHouse = z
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

    email: z
      .string({ required_error: 'Необходимо заполнить форму' })
      .min(2, 'Минимальная длина - 2 символа')
      .max(64, 'Максимальная  длина - 64 символа')
      .email('Это не валидный email'),
    phoneNumber: z.string({ required_error: 'Необходимо заполнить форму' }),

    country: z.string({ required_error: 'Необходимо заполнить форму' }).optional(),
    region: z.string({ required_error: 'Необходимо заполнить форму' }),
    city: z.string({ required_error: 'Необходимо заполнить форму' }),
    district: z.string({ required_error: 'Необходимо заполнить форму' }),
    street: z.string({ required_error: 'Необходимо заполнить форму' }),
    houseNumber: z.string({ required_error: 'Необходимо заполнить форму' }),
    buildNumber: z.string({ required_error: 'Необходимо заполнить форму' }).optional(),

    agreement: z.boolean({ required_error: 'Необходимо заполнить форму' }),
    insuranceStartDate: z.date({ required_error: 'Необходимо заполнить форму' }),
    insuranceEndDate: z.date({ required_error: 'Необходимо заполнить форму' }),

    whereFacilityIssued: z.date({ required_error: 'Необходимо заполнить форму' }),
  })
  .merge(DocumentSchema);

export type HouseFormType = z.infer<typeof HouseSchema>;
