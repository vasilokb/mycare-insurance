import { getNMonthAgoDate } from '../dateUtils';

describe('Тесты работоспособности функции getNMonthAgoDate', () => {
  test('Корректное значение', () => {
    const numberOfMonths = 3;
    const date = getNMonthAgoDate(numberOfMonths).getMonth();
    const currentDate = new Date().getMonth();
    expect(currentDate - date).toBe(numberOfMonths);
  });

  test('Корректность типа возвращаемого из функции', () => {
    expect(getNMonthAgoDate(5)).toBeInstanceOf(Date);
  });

  test('Нижнее значение (1)', () => {
    expect(() => {
      getNMonthAgoDate(0);
    }).toThrow(new Error('incorrect param in function getNMonthAgoDate'));

    expect(() => {
      getNMonthAgoDate(-10);
    }).toThrow(new Error('incorrect param in function getNMonthAgoDate'));
  });

  test('Вызов функцию с некорректным типом аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getNMonthAgoDate('5');
    }).toThrow(new Error('incorrect param in function getNMonthAgoDate'));
  });

  test('Вызов функцию без аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getNMonthAgoDate();
    }).toThrow(new Error('incorrect param in function getNMonthAgoDate'));
  });
});
