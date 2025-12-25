import { TOfficeHoursParams } from '../types';

export const isOfficeOpen = (officeHoursParams: TOfficeHoursParams): string => {
  const now = new Date();
  const dayOfWeek = now.getDay();

  const weekType: 'weekday' | 'weekend' =
    dayOfWeek === 0 || dayOfWeek === 6 ? 'weekend' : 'weekday';

  const hours = officeHoursParams[weekType];

  if (
    !hours ||
    !hours.startTime ||
    !hours.endTime ||
    !hours.lunchStartTime ||
    !hours.lunchEndTime
  ) {
    return 'Сейчас закрыт';
  }

  const { startTime, endTime, lunchStartTime, lunchEndTime } = hours;

  const timeToMinutes = (timeStr: string): number => {
    if (!timeStr) {
      throw new Error('Invalid time string');
    }
    const [hours, minutes] = timeStr.split(':').map(Number);
    return hours * 60 + minutes;
  };

  const currentMinutes = now.getHours() * 60 + now.getMinutes();

  const startMinutes = timeToMinutes(startTime);
  const endMinutes = timeToMinutes(endTime);
  const lunchStartMinutes = timeToMinutes(lunchStartTime);
  const lunchEndMinutes = timeToMinutes(lunchEndTime);

  if (currentMinutes < startMinutes || currentMinutes > endMinutes) {
    return 'Сейчас закрыт';
  }

  if (currentMinutes >= lunchStartMinutes && currentMinutes <= lunchEndMinutes) {
    return 'Сейчас закрыт';
  }

  return 'Сейчас открыт';
};
