import { schemeStepOneFlat } from '../StepOneFlat/schemeStepOneFlat';

describe('schemeStepOneFlat', () => {
  const validData = {
    cityFlat: 'Москва',
    squareFlat: '50',
    priceFlat: '300000',
    flatBirth: new Date(2000, 0, 1),
    priceFinishing: '500000',
    riskFlat: 'ПОЖАР',
    paymentFrequency: '12',
    usageFlat: 'RENT',
  };

  test('валидные данные проходят валидацию', () => {
    expect(schemeStepOneFlat.safeParse(validData).success).toBe(true);
  });

  test('отрицательные случаи - пустые обязательные поля', () => {
    const invalidData = { ...validData, cityFlat: '' };
    const result = schemeStepOneFlat.safeParse(invalidData);
    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.some((issue) => issue.path.includes('cityFlat'))).toBe(true);
    }
  });

  test('некорректный формат squareFlat (не число)', () => {
    const invalidData = { ...validData, squareFlat: 'abc' };
    const result = schemeStepOneFlat.safeParse(invalidData);
    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.some((issue) => issue.message === 'Только цифры')).toBe(true);
    }
  });

  test('squareFlat меньше минимального значения', () => {
    const invalidData = { ...validData, squareFlat: '17' };
    const result = schemeStepOneFlat.safeParse(invalidData);
    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.some((issue) => issue.message === 'Площадь не менее 18 м2')).toBe(
        true
      );
    }
  });

  test('flatBirth позже текущей даты', () => {
    const futureDate = new Date();
    futureDate.setFullYear(futureDate.getFullYear() + 1);
    const invalidData = { ...validData, flatBirth: futureDate };
    const result = schemeStepOneFlat.safeParse(invalidData);
    expect(result.success).toBe(false);
    if (!result.success) {
      expect(
        result.error.issues.some((issue) => issue.message === 'Максимальный год - текущий')
      ).toBe(true);
    }
  });

  test('flatBirth раньше минимальной даты', () => {
    const oldDate = new Date(1920, 0, 1);
    const invalidData = { ...validData, flatBirth: oldDate };
    const result = schemeStepOneFlat.safeParse(invalidData);
    expect(result.success).toBe(false);
    if (!result.success) {
      expect(result.error.issues.some((issue) => issue.message === 'Минимальный год - 1930')).toBe(
        true
      );
    }
  });
});
