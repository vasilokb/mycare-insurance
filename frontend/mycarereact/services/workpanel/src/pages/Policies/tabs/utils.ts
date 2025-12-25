import { DmsPolicy } from 'shared/mocks/dmsPolicies';

export const parseDate = (value: string): Date | null => {
  const [day, month, year] = value.split('.').map(Number);
  if (!day || !month || !year) return null;
  return new Date(year, month - 1, day);
};

export const filterByDate = (items: DmsPolicy[], dateValue: string) => {
  if (!dateValue) return items;

  const target = new Date(dateValue);
  return items.filter((item) => {
    const start = parseDate(item.validityStart);
    const end = parseDate(item.validityEnd);
    if (!start || !end) return false;
    return start <= target && target <= end;
  });
};
