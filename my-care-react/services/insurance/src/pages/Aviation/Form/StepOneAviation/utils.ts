import { z } from 'zod';

export const schemePolicyDate = (
  { startDate, endDate }: { startDate: Date; endDate: Date },
  ctx: z.RefinementCtx
) => {
  startDate?.setHours(0, 0, 0, 0);
  endDate?.setHours(0, 0, 0, 0);
  if (!startDate) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Пожалуйста, заполните поле',
      path: ['startDate'],
    });
  }
  if (!endDate) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Пожалуйста, заполните поле',
      path: ['endDate'],
    });
  }
  if (endDate < startDate) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Дата окончания раньше даты начала страхования',
      path: ['endDate'],
    });
  }

  const today = new Date();
  today.setHours(0, 0, 0, 0);
  if (startDate < today) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Дата начала раньше сегодняшнего дня',
      path: ['startDate'],
    });
  }

  const minDate = new Date(startDate);
  minDate.setHours(0, 0, 0, 0);
  minDate.setDate(minDate.getDate() + 30);
  if (endDate < minDate) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Минимальная дата страхования 30 дней',
      path: ['endDate'],
    });
  }
  const maxDate = new Date();
  maxDate.setHours(0, 0, 0, 0);
  maxDate.setFullYear(maxDate.getFullYear() + 3);
  if (endDate > maxDate) {
    ctx.addIssue({
      code: z.ZodIssueCode.custom,
      message: 'Максимальный срок страхования 3 года',
      path: ['endDate'],
    });
  }
};
