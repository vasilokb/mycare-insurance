import { schemeStepOneAviation } from '../StepOneAviation/schemeStepOneAviation';

describe('schemeStepOneAviation validation', () => {
  const validData = {
    aircraftType: 'LA',
    pilotQualification: true,
    flightPurpose: ['AMORK'],
    sumInsured: '1000000',
    crewCount: 3,
    amountOneCrew: '1000000',
    passengersCount: 5,
    amountOnePass: '1000000',
    medicine: true,
    personalItems: true,
    policyDate: {
      startDate: new Date('2025-10-12'),
      endDate: new Date('2026-01-01'),
      certificateValidity: new Date('2026-12-12'),
    },
    paymentFrequency: 'SIX',
  };

  it('валидные данные проходят проверку', () => {
    expect(() => schemeStepOneAviation.parse(validData)).not.toThrow();
  });

  it('отсутствие обязательных полей вызывает ошибку', () => {
    const invalidData = { ...validData };
    delete invalidData.aircraftType;
    expect(() => schemeStepOneAviation.parse(invalidData)).toThrow();
  });

  it('некорректная дата вызывает ошибку', () => {
    const invalidData = { ...validData, policyDate: { startDate: 'invalid' } };
    expect(() => schemeStepOneAviation.parse(invalidData)).toThrow();
  });

  it('crewCount не может быть нулем или отрицательным', () => {
    const invalidData = { ...validData, crewCount: 0 };
    expect(() => schemeStepOneAviation.parse(invalidData)).toThrow();
    invalidData.crewCount = -1;
    expect(() => schemeStepOneAviation.parse(invalidData)).toThrow();
  });
});
