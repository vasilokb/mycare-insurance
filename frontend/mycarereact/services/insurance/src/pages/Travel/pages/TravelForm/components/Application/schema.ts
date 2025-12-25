import { z } from 'zod';
const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});
export const ApplicationSchema = z.object({
  seriesPassport: z.string({ required_error: 'Пожалуйста заполните поле' }),
  numberPassport: z.string({ required_error: 'Пожалуйста заполните поле' }),
  nameFacilityIssued: z.string({ required_error: 'Пожалуйста заполните поле' }),
  whereFacilityIssued: defaultValidationSchema,

  firstName: z.string({ required_error: 'Пожалуйста заполните поле' }),
  lastName: z.string({ required_error: 'Пожалуйста заполните поле' }),
  middleName: z.string({ required_error: 'Пожалуйста заполните поле' }),
  dateOfBirth: z.date().optional(),

  country: z.string().optional(),
  region: z.string().optional(),
  city: z.string({ required_error: 'Пожалуйста заполните поле' }),
  district: z.string().optional(),
  street: z.string({ required_error: 'Пожалуйста заполните поле' }),
  houseNumber: z.string({ required_error: 'Пожалуйста заполните поле' }),
  buildNumber: z.string().optional(),
  apartNumber: z.string({ required_error: 'Пожалуйста заполните поле' }),

  agreement: z.boolean({ required_error: 'Пожалуйста заполните поле' }),

  email: z.string({ required_error: 'Пожалуйста заполните поле' }),
  phoneNumber: z.string({ required_error: 'Пожалуйста заполните поле' }),
});
