import { schemeStepThreeAviation } from '../StepThreeAviation/schemeStepThreeAviation';

describe('schemeStepThreeAviation validation', () => {
  const validData = {
    registrationNumber: 'AB-12345',
    operatorName: 'Иван Иванов Иванович',
    certificateNumber: 'AB12345',
    certificateValidity: new Date('2025-12-31'),
  };

  it('допустимые данные проходят валидацию', () => {
    expect(() => schemeStepThreeAviation.parse(validData)).not.toThrow();
  });

  it('отсутствие обязательных полей вызывает ошибку', () => {
    const invalidData = { ...validData };
    delete invalidData.registrationNumber;

    expect(() => schemeStepThreeAviation.parse(invalidData)).toThrow();
  });

  it('некорректный формат registrationNumber вызывает ошибку', () => {
    const invalidData = { ...validData, registrationNumber: 'XYZ-123' };
    expect(() => schemeStepThreeAviation.parse(invalidData)).toThrow();
  });

  it('некорректное имя оператора вызывает ошибку', () => {
    const invalidData = { ...validData, operatorName: 'Иван123' };
    expect(() => schemeStepThreeAviation.parse(invalidData)).toThrow();
  });

  it('корректный номер сертификата вызывает ошибку при неправильном формате', () => {
    const invalidData = { ...validData, certificateNumber: 'abc' };
    expect(() => schemeStepThreeAviation.parse(invalidData)).toThrow();
  });

  it('некорректная дата сертификата вызывает ошибку', () => {
    const invalidData = { ...validData, certificateValidity: 'не дата' };
    expect(() => schemeStepThreeAviation.parse(invalidData)).toThrow();
  });
});
