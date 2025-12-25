import { phoneUtils } from '../phoneUtils';

describe('phone utils', () => {
  // ---------------------  getPhone  -----------------------------
  test('getPhone 1234567890', () => {
    expect(phoneUtils.getPhone(1234567890)).toBe('+7 (123) 456-78-90');
  });
  test('getPhone 1234567890 as string', () => {
    expect(phoneUtils.getPhone('1234567890')).toBe('+7 (123) 456-78-90');
  });
  test('getPhone 123', () => {
    expect(phoneUtils.getPhone(123)).toBe('+7 123');
  });
  test('getPhone long string', () => {
    expect(phoneUtils.getPhone('123'.repeat(5))).toBe('+7 1231231231');
  });

  // ---------------------  getClearPhone  -----------------------------
  test('getClearPhone +7 (123) 456-78-90', () => {
    expect(phoneUtils.getClearPhone('+7 (123) 456-78-90')).toBe(1234567890);
  });
  test('getClearPhone long string', () => {
    expect(phoneUtils.getClearPhone('+7 (123) 456-78-90'.repeat(3))).toBe(1234567890);
  });
  it('getClearPhone wrong string', () => {
    expect(() => phoneUtils.getClearPhone('phoneNumber')).toThrow('Невалидный номер телефона');
  });
});
