import { z } from 'zod';
const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});
export const schemeStepTwoAviation = z.object({
  name: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  surname: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  lastname: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  userBith: defaultValidationSchema,
  seriesPass: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  numberPass: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  datePass: defaultValidationSchema,
  paswOut: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  email: z.string().email(),
  phone: z
    .string({ required_error: 'Пожалуйста, заполните поле' })
    .nonempty('Пожалуйста, заполните поле'),
  country: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  region: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  city: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  street: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  numberHouse: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  numberFrame: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  numberApartment: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
