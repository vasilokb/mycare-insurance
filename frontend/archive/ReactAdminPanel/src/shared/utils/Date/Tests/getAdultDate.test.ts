import { getAdultDate } from '../dateUtils';

describe('Тесты работоспособности функции getAdultDate', () => {
  test('Корректное значение', () => {
    const adultDate = getAdultDate().getFullYear();
    const currentDate = new Date().getFullYear();
    expect(currentDate - adultDate).toBe(18);
  });

  test('Корректный тип', () => {
    expect(getAdultDate()).toBeInstanceOf(Date);
  });
});
