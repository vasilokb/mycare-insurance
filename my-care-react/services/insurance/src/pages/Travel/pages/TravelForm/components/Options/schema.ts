import { z } from 'zod';
import { getNMonthAgoDate, getNYearsAgoDate } from 'shared/utils/Date/dateUtils';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});
const minDateBirth = getNYearsAgoDate(70);
const maxDateBirth = getNMonthAgoDate(1);
const dateValidSeventyAndMonth = defaultValidationSchema.refine(
  (date) => date >= minDateBirth && date <= maxDateBirth,
  {
    message: `Для вашего возраста страхование не предоставляется`,
  }
);

const MainOptionsSchema = z.object({
  medicalExpenses: z.boolean().optional(),
  medicalTransportation: z.boolean().optional(),
  urgentMessages: z.boolean().optional(),
  repatriation: z.boolean().optional(),
  emergencyDentalCare: z.boolean().optional(),
  transportationExpenses: z.boolean().optional(),
  documentLoss: z.boolean().optional(),
  legalAssistance: z.boolean().optional(),
  thirdPartyLiability: z.boolean().optional(),
  luggageInsurance: z.boolean().optional(),
  visitCancel: z.boolean().optional(),
  observation: z.boolean().optional(),
});

const AdditionalOptionsSchema = z.object({
  cancelVisit: z.boolean().optional(),
  accident: z.boolean().optional(),
  personalBelongings: z.boolean().optional(),
  apartment: z.boolean().optional(),
  pregnancyComplication: z.boolean().optional(),
});

export const OptionsSchema = z
  .object({
    individualId: z.string({
      required_error: 'Пожалуйста, заполните поле',
    }),
    visitCountry: z.string({
      required_error: 'Пожалуйста, заполните поле',
    }),
    paymentFrequency: z.string(),
    typesSport: z.string({ required_error: 'Пожалуйста, заполните поле' }),
    travelDate: z
      .object({
        visitStartDate: defaultValidationSchema,
        visitEndDate: defaultValidationSchema,
      })
      .partial()
      .superRefine((value, ctx) => {
        const { visitStartDate, visitEndDate } = value;
        if (!visitStartDate) {
          ctx.addIssue({
            code: z.ZodIssueCode.custom,
            message: 'Пожалуйста, заполните поле',
            path: ['visitStartDate'],
          });
        }
        if (!visitEndDate) {
          ctx.addIssue({
            code: z.ZodIssueCode.custom,
            message: 'Пожалуйста, заполните поле',
            path: ['visitEndDate'],
          });
        }

        if (visitStartDate && visitEndDate < visitStartDate) {
          ctx.addIssue({
            code: z.ZodIssueCode.custom,
            message: 'Дата окончания поездки не может быть раньше даты начала поездки',
            path: ['visitEndDate'],
          });
        }
        const maxDateStartTravel = new Date();
        maxDateStartTravel.setHours(0, 0, 0, 0);
        maxDateStartTravel.setFullYear(maxDateStartTravel.getFullYear() + 1);
        if (visitStartDate > maxDateStartTravel) {
          ctx.addIssue({
            code: z.ZodIssueCode.custom,
            message: `Нельзя оформить поездку за год вперед`,
            path: ['visitStartDate'],
          });
        }
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        if (visitStartDate < today) {
          ctx.addIssue({
            code: z.ZodIssueCode.custom,
            message: `Нельзя оформить поездку прошедшей датой`,
            path: ['visitStartDate'],
          });
        }
      }),
    insuredBirthDate: dateValidSeventyAndMonth,
    program: z.string(),
  })
  .merge(MainOptionsSchema)
  .merge(AdditionalOptionsSchema);
