import {
  getAdultDate,
  getNYearsAgoDate,
  getDateNYearsAfterDate,
  getDateNDaysAfterDate,
  getNMonthAgoDate,
  getDatePlusOneDay,
} from '../Date/dateUtils';

describe('Date utility functions', () => {
  beforeEach(() => {
    jest.useFakeTimers();
    jest.setSystemTime(new Date('2023-01-01'));
  });

  afterEach(() => {
    jest.useRealTimers();
  });

  describe('getAdultDate', () => {
    it('should return date 18 years ago', () => {
      const result = getAdultDate();
      expect(result.getFullYear()).toBe(2005);
    });
  });

  describe('getNYearsAgoDate', () => {
    it('should return date N years ago', () => {
      const result = getNYearsAgoDate(10);
      expect(result.getFullYear()).toBe(2013);
    });

    it('should throw error for invalid years', () => {
      expect(() => getNYearsAgoDate(-1)).toThrow();
      expect(() => getNYearsAgoDate(NaN)).toThrow();
    });
  });

  describe('getDateNYearsAfterDate', () => {
    it('should add N years to given date', () => {
      const date = new Date('2020-01-01');
      const result = getDateNYearsAfterDate(date, 5);
      expect(result.getFullYear()).toBe(2025);
    });

    it('should throw error for invalid input', () => {
      expect(() => getDateNYearsAfterDate(new Date(), -1)).toThrow();
      expect(() => getDateNYearsAfterDate(new Date(), NaN)).toThrow();
      expect(() => getDateNYearsAfterDate(null, 5)).toThrow();
    });
  });

  describe('getDateNDaysAfterDate', () => {
    it('should add N days to given date', () => {
      const date = new Date('2023-01-01');
      const result = getDateNDaysAfterDate(date, 10);
      expect(result.getDate()).toBe(11);
    });

    it('should handle month overflow', () => {
      const date = new Date('2023-01-25');
      const result = getDateNDaysAfterDate(date, 10);
      expect(result.getMonth()).toBe(1);
      expect(result.getDate()).toBe(4);
    });

    it('should throw error for invalid input', () => {
      expect(() => getDateNDaysAfterDate(new Date(), -1)).toThrow();
      expect(() => getDateNDaysAfterDate(new Date(), NaN)).toThrow();
      expect(() => getDateNDaysAfterDate(null, 5)).toThrow();
    });
  });

  describe('getNMonthAgoDate', () => {
    it('should return date N months ago', () => {
      const result = getNMonthAgoDate(2);
      expect(result.getMonth()).toBe(10);
      expect(result.getFullYear()).toBe(2022);
    });

    it('should handle year overflow', () => {
      const result = getNMonthAgoDate(12);
      expect(result.getFullYear()).toBe(2022);
      expect(result.getMonth()).toBe(0);
    });

    it('should throw error for invalid input', () => {
      expect(() => getNMonthAgoDate(-1)).toThrow();
      expect(() => getNMonthAgoDate(NaN)).toThrow();
    });
  });

  describe('getDatePlusOneDay', () => {
    it('should return date string with +1 day', () => {
      const date = new Date('2023-01-01');
      const result = getDatePlusOneDay(date);
      expect(result).toBe('2023-1-2');
    });

    it('should handle month overflow', () => {
      const date = new Date('2023-01-31');
      const result = getDatePlusOneDay(date);
      expect(result).toBe('2023-1-32');
    });

    it('should handle year overflow', () => {
      const date = new Date('2023-12-31');
      const result = getDatePlusOneDay(date);
      expect(result).toBe('2023-12-32');
    });
  });
});
