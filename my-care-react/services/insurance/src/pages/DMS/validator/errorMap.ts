import z from 'zod';

export const DMSFormErrorMap: z.ZodErrorMap = (error, ctx) => {
  const fieldName = error.path[0];
  switch (fieldName) {
    case 'insuranceCity':
    case 'insuranceStartDate':
    case 'firstNameOfInsured':
    case 'lastNameOfInsured':
      return { message: 'Пожалуйста, заполните поле' };
    case 'genderOfInsured':
      return { message: 'выберите ваш пол' };
    case 'agreement':
      return { message: 'Необходимо дать согласие на обработку данных' };
    case 'insuranceEndDate': {
      return { message: `` };
    }
    default:
      return { message: ctx.defaultError };
  }
};
