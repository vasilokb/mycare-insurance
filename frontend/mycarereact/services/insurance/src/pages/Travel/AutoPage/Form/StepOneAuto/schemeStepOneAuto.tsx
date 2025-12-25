import { z } from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepOneAuto = z.object({
  carMake: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .min(1, 'Необходимо заполнить форму')
    .max(20, 'Строка не должна превышать 20 символов')
    .regex(/^[a-zA-Z\s-]*$/, 'Строка может содержать только латиницу, тире и пробелы')
    .refine(
      (value) => !/(--|\s\s)/.test(value),
      'Не допускаются подряд 2 и более тире или пробелов'
    ),
  // модель авто
  carModel: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .min(1, 'Необходимо заполнить форму')
    .max(50, 'Строка не должна превышать 50 символов')
    .regex(/^[a-zA-Z\s-\d]*$/, 'Строка может содержать только латиницу,цифры, тире и пробелы')
    .refine(
      (value) => !/(--|\s\s)/.test(value),
      'Не допускаются подряд 2 и более тире или пробелов'
    ),
  // номер авто
  carNumber: z
    .string({ required_error: 'Необходимо заполнить форму' })
    .min(6, 'Номерной знак должен содержать 6 символов')
    .max(6, 'Номерной знак должен содержать 6 символов')
    .regex(/^[АВЕКМНОРСТУХ]\d{3}[АВЕКМНОРСТУХ]{2}$/, 'Неверный формат'),
  // год выпуска авто
  carBirth: defaultValidationSchema.refine(
    (date) => date.getFullYear() <= 2025,
    'Год должен быть не позже 2025'
  ),
  // город регистрации авто
  carCountryRegistration: z.string({ required_error: 'Необходимо заполнить форму' }),
  // VIN
  VIN: z
    .string({ required_error: 'Необходимо заполнить поле' })
    .length(17, 'Длина должна быть 17 символов')
    .regex(
      /^[A-HJ-NPR-Za-hj-npr-z\d]{17}$/,
      'Допустимые символы: латиница (a-z A-Z), исключены I, O и Q'
    ),
  dateDeparture: z.date({ required_error: 'Необходимо заполнить форму' }),
  dateReturn: z.date({
    required_error: 'Необходимо заполнить форму',
  }),
  registeredCar: z.boolean({ required_error: 'Необходимо заполнить поле' }),

  // тип авто
  typeCar: z.string({ required_error: 'Необходимо заполнить поле' }),
  // тип кузова
  typeBodyCar: z
    .string({ required_error: 'Необходимо заполнить поле' })
    .max(50, 'Максимальная длина - 50 символов')
    .min(1, 'Минимальная длина - 1 символ')
    .regex(/^[a-zA-Zа-яА-ЯёЁ\s-]+$/, 'Допустимые символы - латиница, кириллица, тире, пробел'),
  // мощность
  horsePower: z
    .string({ required_error: 'Необходимо заполнить поле' })
    .max(3, 'Максимальная длина - 3 символа')
    .regex(/^\d+$/, 'Допустимы только цифры')
    .transform((value) => Number(value)),
  // ПТС
  passportCar: z
    .string({ required_error: 'Необходимо заполнить поле' })
    .regex(
      /^\d{2}[a-zA-Z]{2}\d{6}$/,
      'Строка должна содержать: 2 цифры, затем 2 буквы (латиница), и 6 цифр'
    )
    .length(10, 'Длина должна быть 10 символов'),
  // вид страхования
  typeInsurance: z.string(),
  autoTypes: z.string(),
  paymentFrequency: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
