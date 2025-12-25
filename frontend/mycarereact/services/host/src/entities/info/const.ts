import { TWorkDays } from '@packages/shared/src/entities/info';

export const workDays: Record<TWorkDays, string> = {
  FIVE_TWO: 'Пн - Пт',
  SIX_ONE: 'Пн - Сб',
  SEVEN_ZERO: 'Без выходных',
};
