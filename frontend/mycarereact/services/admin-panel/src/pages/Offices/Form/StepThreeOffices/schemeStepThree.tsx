import { z } from 'zod';

export const schemeStepThreeOffice = z.object({
  workDays: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  startTimeWeekday: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  endTimeWeekday: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  lunchStartWeekday: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  lunchEndWeekday: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  startTimeWeekend: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  endTimeWeekend: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  lunchStartWeekend: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
  lunchEndWeekend: z.string().nonempty({ message: 'Пожалуйста, заполните поле' }),
});
