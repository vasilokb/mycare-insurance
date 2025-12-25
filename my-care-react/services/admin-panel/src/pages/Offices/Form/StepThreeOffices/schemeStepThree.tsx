import { z } from 'zod';

export const schemeStepThreeOffice = z.object({
  workDays: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  startTimeWeekday: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  endTimeWeekday: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  lunchStartWeekday: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  lunchEndWeekday: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  startTimeWeekend: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  endTimeWeekend: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  lunchStartWeekend: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  lunchEndWeekend: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
