import z from 'zod';

const defaultValidationSchema = z.date({
  errorMap: (issue) => {
    return {
      message: issue.code === 'invalid_date' ? 'Некорректная дата' : 'Пожалуйста, заполните поле',
    };
  },
});

export const InsuredPeriodSchema = z.object({
  insurancePeriod: z
    .object({
      insuranceStartDate: defaultValidationSchema.refine((date) => {
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        return date >= today;
      }, 'Дата должна быть больше текущей'),
      insuranceEndDate: defaultValidationSchema,
    })
    .partial()
    .superRefine((value, ctx) => {
      const { insuranceStartDate, insuranceEndDate } = value;

      if (!insuranceStartDate) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: 'Пожалуйста, заполните поле',
          path: ['insuranceStartDate'],
        });
      }
      if (!insuranceEndDate) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: 'Пожалуйста, заполните поле',
          path: ['insuranceEndDate'],
        });
      }

      if (insuranceStartDate && insuranceEndDate < insuranceStartDate) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: 'Дата окончания страхования не может быть раньше даты начала',
          path: ['insuranceEndDate'],
        });
      }
      const maxDateStartTravel = new Date();
      maxDateStartTravel.setHours(0, 0, 0, 0);
      maxDateStartTravel.setFullYear(maxDateStartTravel.getFullYear() + 1);
      if (insuranceStartDate > maxDateStartTravel) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: `Нельзя оформить поездку за год вперед`,
          path: ['insuranceStartDate'],
        });
      }
      const today = new Date();
      today.setHours(0, 0, 0, 0);
      if (insuranceStartDate < today) {
        ctx.addIssue({
          code: z.ZodIssueCode.custom,
          message: `Нельзя оформить поездку прошедшей датой`,
          path: ['insuranceStartDate'],
        });
      }
    }),
});
