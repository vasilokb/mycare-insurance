import { getDateNYearsAfterDate } from '../dateUtils';

describe('Тесты работоспособности функции getDateNYearsAfterDate', () => {
  test('Корректное значение', () => {
    const numberOfYears = 5;
    const initialDate = new Date();
    const date = getDateNYearsAfterDate(initialDate, numberOfYears).getFullYear();
    const currentDate = new Date().getFullYear();
    expect(date - currentDate).toBe(numberOfYears);
  });

  test('Корректность типа возвращаемого из функции', () => {
    expect(getDateNYearsAfterDate(new Date(), 5)).toBeInstanceOf(Date);
  });

  test('Нижнее значение аргумента "год" (1)', () => {
    expect(() => {
      getDateNYearsAfterDate(new Date(), 0);
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));

    expect(() => {
      getDateNYearsAfterDate(new Date(), -10);
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));
  });

  test('Вызов функцию с некорректным типом аргумента', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNYearsAfterDate(new Date(), '5');
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));

    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNYearsAfterDate('2012,02,01', 2);
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));
  });

  test('Вызов функцию без аргумента или аргументов', () => {
    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNYearsAfterDate();
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));

    expect(() => {
      // @ts-expect-error test incorrect value
      getDateNYearsAfterDate(new Date());
    }).toThrow(new Error('incorrect param in function getDateNYearsAfterDate'));
  });
});
