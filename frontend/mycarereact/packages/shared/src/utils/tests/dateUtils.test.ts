import { dateUtils } from '../dateUtils';

describe('date utils', () => {
  // ---------------------  getAge  -----------------------------
  test('getAge 2000-01-01 === 25', () => {
    expect(dateUtils.getAge('2000-01-01')).toBe(25);
  });
  test('getAge 2026-01-01 === -1', () => {
    expect(dateUtils.getAge('2026-01-01')).toBe(-1);
  });

  // ---------------------  checkIssuedDate  -----------------------------
  test('checkIssuedDate 2005-01-01 , 2020-01-01 === false', () => {
    expect(dateUtils.checkIssuedDate('2005-01-01', '2020-01-01')).toBe(false);
  });
  test('checkIssuedDate 2005-01-01 , 2026-01-01 === false', () => {
    expect(dateUtils.checkIssuedDate('2005-01-01', '2026-01-01')).toBe(true);
  });

  // ---------------------  isAdult  -----------------------------
  test('isAdult 2005-01-01 === false', () => {
    expect(dateUtils.isAdult('2005-01-01')).toBe(true);
  });
  test('isAdult 2026-01-01 === false', () => {
    expect(dateUtils.isAdult('2026-01-01')).toBe(false);
  });

  // ---------------------  getDaysForExpire  -----------------------------
  test('getDaysForExpire 2025-04-30 === 7', () => {
    expect(dateUtils.getDaysForExpire('2025-04-30')).toBe(
      (() => {
        const timeDifference = new Date('2025-04-30').getTime() - new Date().getTime();
        if (timeDifference < 0) {
          return 0;
        }

        const daysRemaining = Math.ceil(timeDifference / (1000 * 3600 * 24));
        return daysRemaining;
      })()
    );
  });
  test('getDaysForExpire 04-30 === 0', () => {
    expect(dateUtils.getDaysForExpire('04-30')).toBe(0);
  });

  // ---------------------  getDate  -----------------------------
  test('getDate 2025-04-23 === 23 апреля, 2025', () => {
    expect(dateUtils.getDate('2025-04-23')).toBe('23 апреля 2025 г.');
  });
  test('getDate new Date as 23 апреля, 2025', () => {
    expect(dateUtils.getDate(new Date('2025-04-23'))).toBe('23 апреля 2025 г.');
  });
  test('getDate 1735678800000 as 23 апреля, 2025', () => {
    expect(dateUtils.getDate(new Date('2025-04-23').getTime())).toBe('23 апреля 2025 г.');
  });

  // ---------------------  getAdjustedDate  -----------------------------
  test('getAdjustedDate 2025 - 15 year as 2010', () => {
    expect(dateUtils.getAdjustedDate(-15).getFullYear()).toBe(new Date().getFullYear() - 15);
  });
  test('getAdjustedDate 2025 + infinity year as 2025', () => {
    expect(dateUtils.getAdjustedDate(Infinity).getFullYear()).toBe(new Date().getFullYear());
  });
  test('getAdjustedDate 2025 +3 year as 2028', () => {
    expect(dateUtils.getAdjustedDate(3).getFullYear()).toBe(new Date().getFullYear() + 3);
  });
});
