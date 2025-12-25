import { schemeStepTwoAviation } from '../StepTwoAviation/schemeStepTwoAviation';

describe('schemeStepTwoAviation validation', () => {
  const validData = {
    name: 'Иван',
    surname: 'Иванов',
    lastname: 'Иванович',
    userBith: new Date('1990-01-01'),
    seriesPass: '1123',
    numberPass: '123456',
    datePass: new Date('2020-01-01'),
    paswOut: 'ОУФМС РОССИИ ПО МОСКОВСКОЙ ОБЛАСТИ',
    email: 'test@gmail.com',
    phone: '+7 (999) 999 99 99',
    country: 'Россия',
    region: 'Московская область',
    city: 'Москва',
    street: 'Ленина',
    numberHouse: '10',
    numberFrame: '5A',
    numberApartment: '12',
  };

  it('допустимые данные проходят валидацию', () => {
    expect(() => schemeStepTwoAviation.parse(validData)).not.toThrow();
  });

  it('отсутствие обязательных полей вызывает ошибку', () => {
    const invalidData = { ...validData };
    delete invalidData.name;
    expect(() => schemeStepTwoAviation.parse(invalidData)).toThrow();
  });

  it('некорректная дата пользователя вызывает ошибку', () => {
    const invalidData = { ...validData, userBith: 'не дата' };
    expect(() => schemeStepTwoAviation.parse(invalidData)).toThrow();
  });

  it('некорректный email вызывает ошибку', () => {
    const invalidData = { ...validData, email: 'неправильный_email' };
    expect(() => schemeStepTwoAviation.parse(invalidData)).toThrow();
  });

  it('некорректный телефон вызывает ошибку', () => {
    const invalidData = { ...validData, phone: '' };
    expect(() => schemeStepTwoAviation.parse(invalidData)).toThrow();
  });
});
