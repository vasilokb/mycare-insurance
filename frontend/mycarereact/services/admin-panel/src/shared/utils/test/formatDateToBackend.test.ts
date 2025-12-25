import { formatDateToBackend } from '../Date/formatDateToBack';

describe('formatDateToBackend', () => {
  it('should format Date object to DD-MM-YYYY string', () => {
    const date = new Date(2023, 5, 15);
    const result = formatDateToBackend(date);
    expect(result).toBe('15-06-2023');
  });

  it('should format ISO string to DD-MM-YYYY string', () => {
    const result = formatDateToBackend('2023-06-15T00:00:00.000Z');
    expect(result).toBe('15-06-2023');
  });

  it('should format short date string to DD-MM-YYYY string', () => {
    const result = formatDateToBackend('06/15/2023');
    expect(result).toBe('15-06-2023');
  });

  it('should pad single digit month and day with leading zeros', () => {
    const date = new Date(2023, 0, 1);
    const result = formatDateToBackend(date);
    expect(result).toBe('01-01-2023');
  });

  it('should return empty string for undefined input', () => {
    const result = formatDateToBackend(undefined);
    expect(result).toBe('');
  });

  it('should return empty string for null input', () => {
    const result = formatDateToBackend(null);
    expect(result).toBe('');
  });

  it('should return empty string for empty string input', () => {
    const result = formatDateToBackend('');
    expect(result).toBe('');
  });

  it('should return empty string for invalid date string', () => {
    const result = formatDateToBackend('invalid-date');
    expect(result).toBe('');
  });

  it('should return empty string for invalid Date object', () => {
    const result = formatDateToBackend(new Date('invalid-date'));
    expect(result).toBe('');
  });

  it('should handle number input (timestamp)', () => {
    const timestamp = new Date(2023, 5, 15).getTime();
    const result = formatDateToBackend(timestamp);
    expect(result).toBe('15-06-2023');
  });

  it('should log error for unexpected input type', () => {
    const consoleSpy = jest.spyOn(console, 'error').mockImplementation(() => {});
    const result = formatDateToBackend({});
    expect(result).toBe('');
    expect(consoleSpy).toHaveBeenCalled();
    consoleSpy.mockRestore();
  });
});
