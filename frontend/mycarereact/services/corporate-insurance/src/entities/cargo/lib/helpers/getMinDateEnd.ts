import { IFormCargoInsurance } from '../types';

export const getMinDateEnd = (
  watch: (field: keyof IFormCargoInsurance) => IFormCargoInsurance[keyof IFormCargoInsurance]
): Date => {
  const insurancePeriod = watch('insurancePeriod') as IFormCargoInsurance['insurancePeriod'];
  const insuranceStartDate = insurancePeriod?.insuranceStartDate;

  const today = insuranceStartDate ? new Date(insuranceStartDate) : new Date();
  today.setHours(0, 0, 0, 0);

  return new Date(today.setDate(today.getDate() + 1));
};
