import { getAdultDate } from '../dateUtils';

describe('Tests getAdultDate', () => {
  test('Должен возвращать дату 18 лет назад', () => {
    const adultDate = getAdultDate().getFullYear();
    const currentDate = new Date().getFullYear();
    expect(currentDate - adultDate).toBe(18);
  });

  test('Должен возвращать значение типа Date', () => {
    expect(getAdultDate()).toBeInstanceOf(Date);
  });
});
