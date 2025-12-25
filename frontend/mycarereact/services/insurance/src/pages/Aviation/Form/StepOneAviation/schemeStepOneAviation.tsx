import { z } from 'zod';
import { schemePolicyDate } from './utils';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const schemeStepOneAviation = z.object({
  aircraftType: z.string({
    required_error: 'Пожалуйста, выберите тип воздушного судна',
  }),
  pilotQualification: z.boolean({
    required_error: 'Пожалуйста, заполните поле',
  }),
  flightPurpose: z.array(z.string()).min(1, {
    message: 'Пожалуйста, заполните одно или несколько полей',
  }),
  sumInsured: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  crewCount: z
    .number({
      required_error: 'Пожалуйста, заполните поле',
    })
    .positive({ message: 'Не может равнятся нулю или быть меньше нуля' }),
  amountOneCrew: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  passengersCount: z
    .number({
      required_error: 'Пожалуйста, заполните поле',
    })
    .positive({ message: 'Не может равнятся нулю или быть меньше нуля' }),

  amountOnePass: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  medicine: z
    .boolean({
      required_error: 'Пожалуйста, заполните поле',
    })
    .optional(),
  personalItems: z.boolean({
    required_error: 'Пожалуйста, заполните поле',
  }),
  policyDate: z
    .object({
      startDate: defaultValidationSchema,
      endDate: defaultValidationSchema,
      certificateValidity: defaultValidationSchema,
    })
    .partial()
    .superRefine(schemePolicyDate),
  paymentFrequency: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
