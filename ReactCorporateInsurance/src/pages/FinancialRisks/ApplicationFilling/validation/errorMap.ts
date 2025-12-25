import z from 'zod';

export const FormErrorMap: z.ZodErrorMap = (error, ctx) => {
  const fieldName = error.path[0];
  switch (fieldName) {
    case 'startDateDocument':
    case 'endDateDocument':
    case 'insuranceCity':
    case 'typeDocument':
    case 'dateOfBirth':
    case 'dateIssuedDocument':
    case 'insuranceStartDate':
    case 'insuranceEndDate':
    case 'middle':
    case 'dateOfBirthIssued':
      return { message: 'Пожалуйста, заполните поле' };
    case 'dateOfBirthOfInsured':
      return { message: 'Необходимо указать дату рождения' };
    case 'firstNameOfInsured':
      return { message: 'Введите имя' };
    case 'lastNameOfInsured':
      return { message: 'Введите фамилию' };
    case 'genderOfInsured':
      return { message: 'выберите ваш пол' };
    case 'agreement':
      return { message: 'Необходимо дать согласие на обработку данных' };
    default:
      return { message: ctx.defaultError };
  }
};
