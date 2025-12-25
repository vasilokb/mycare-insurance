import { getDateNDaysAfterDate } from '../dateUtils';

describe('Тесты getDateNDaysAfterDate', () => {
  test('Должен возвращать дату N дней после текущей даты', () => {
    const numberOfDays = 5;
    const initialDate = new Date();
    const date = getDateNDaysAfterDate(initialDate, numberOfDays).getDate();
    const currentDate = new Date().getDate();
    expect(date - currentDate).toBe(numberOfDays);
  });

  test('Корректность типа возвращаемого из функции', () => {
    expect(getDateNDaysAfterDate(new Date(), 5)).toBeInstanceOf(Date);
  });

  test('Нижнее значение аргумента "день" (1)', () => {
    expect(() => {
      getDateNDaysAfterDate(new Date(), 0);
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));

    expect(() => {
      getDateNDaysAfterDate(new Date(), -10);
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));
  });

  test('Вызов функцию с некорректным типом аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNDaysAfterDate(new Date(), '5');
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));

    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNDaysAfterDate('2012,02,01', 2);
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));
  });

  test('Вызов функцию без аргумента или аргументов', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNDaysAfterDate();
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));

    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNDaysAfterDate(new Date());
    }).toThrow(new Error('incorrect param in function getDateNDaysAfterDate'));
  });
});
