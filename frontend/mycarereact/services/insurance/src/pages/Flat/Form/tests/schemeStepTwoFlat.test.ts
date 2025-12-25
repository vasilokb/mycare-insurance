import { schemeStepTwoFlat } from '../StepTwoFlat/schemeStepTwoFlat';

describe('schemeStepTwoFlat validation schema', () => {
  const validData = {
    firstName: 'Алексей',
    lastName: 'Иванов',
    middleName: 'Петрович',
    dateOfBirth: new Date('1985-05-20'),
    email: 'test@example.com',
    phoneNumber: '+71234567890',
    country: 'Россия',
    region: 'Московская область',
    city: 'Москва',
    district: 'Центральный',
    street: 'Тверская',
    houseNumber: '12345',
    buildNumber: 'А1',
    apartNumber: '101',
    agreement: true,
    insuranceStartDate: new Date('2023-10-01'),
    insuranceEndDate: new Date('2024-10-01'),
    seriesPassport: '1111',
    numberPassport: '123456',
    nameFacilityIssued: 'УФМС',
  };

  test('валидные данные проходят валидацию', () => {
    expect(() => schemeStepTwoFlat.parse(validData)).not.toThrow();
  });

  test('отрицание, если firstName пустое', () => {
    const data = { ...validData, firstName: '' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Это обязательное поле/);
  });

  test('отрицание, если firstName содержит недопустимые символы', () => {
    const data = { ...validData, firstName: 'a' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Минимальная длина - 2 символа/);
  });

  test('отрицание, если firstName начинается не с заглавной кириллической буквы', () => {
    const data = { ...validData, firstName: 'алексей' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(
      /Строка должна начинаться с заглавной буквы/
    );
  });

  test('отрицание, если email некорректный', () => {
    const data = { ...validData, email: 'invalid-email' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Это не валидный email/);
  });

  test('отрицание, если dateOfBirth раньше 1900 года', () => {
    const data = { ...validData, dateOfBirth: new Date('1899-12-31') };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Неккоректная дата/);
  });

  test('отрицание, если houseNumber не соответствует формату', () => {
    const data = { ...validData, houseNumber: '0123' }; // начинается с 0
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Допустимые символы/);
  });

  test('отрицание, если buildNumber содержит недопустимые символы', () => {
    const data = { ...validData, buildNumber: '@#' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Допустимые символы/);
  });
  test('отрицание, если agreement отсутствует', () => {
    const dataWithoutAgreement = { ...validData };
    delete dataWithoutAgreement.agreement;
    expect(() => schemeStepTwoFlat.parse(dataWithoutAgreement)).toThrowError(
      /Необходимо заполнить форму/
    );
  });

  test('ошибка при agreement = false', () => {
    const data = { ...validData, agreement: false };
    expect(() => schemeStepTwoFlat.parse(data)).toThrowError(/Invalid literal value/);
  });

  test('даты страхования должны быть датами', () => {
    const data = { ...validData, insuranceStartDate: '2023-10-01' };
    expect(() => schemeStepTwoFlat.parse(data)).toThrow();
  });
});
