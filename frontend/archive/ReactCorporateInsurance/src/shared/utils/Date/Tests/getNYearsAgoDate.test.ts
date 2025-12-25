import { getNYearsAgoDate } from '../dateUtils';

describe('Тесты работоспособности функции getNYearsAgoDate', () => {
  test('Корректное значение', () => {
    const numberOfYears = 3;
    const date = getNYearsAgoDate(numberOfYears).getFullYear();
    const currentDate = new Date().getFullYear();
    expect(currentDate - date).toBe(numberOfYears);
  });

  test('Корректность типа возвращаемого из функции', () => {
    expect(getNYearsAgoDate(5)).toBeInstanceOf(Date);
  });

  test('Нижнее значение (1)', () => {
    expect(() => {
      getNYearsAgoDate(0);
    }).toThrow(new Error('incorrect param in function getNYearsAgoDate'));

    expect(() => {
      getNYearsAgoDate(-10);
    }).toThrow(new Error('incorrect param in function getNYearsAgoDate'));
  });

  test('Вызов функцию с некорректным типом аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getNYearsAgoDate('5');
    }).toThrow(new Error('incorrect param in function getNYearsAgoDate'));
  });

  test('Вызов функцию без аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getNYearsAgoDate();
    }).toThrow(new Error('incorrect param in function getNYearsAgoDate'));
  });
});
