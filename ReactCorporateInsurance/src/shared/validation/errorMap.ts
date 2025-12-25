import z from 'zod';

export const FormErrorMap: z.ZodErrorMap = (error, ctx) => {
  const fieldName = error.path[0];
  switch (fieldName) {
    case 'insuranceCity':
    case 'region':
    case 'city':
    case 'district':
    case 'country':
    case 'street':
    case 'houseNumber':
    case 'buildNumber':
    case 'apartNumber':
    case 'documentNum':
    case 'nameFacilityIssued':
    case 'dateIssuedDocument':
    case 'insuranceStartDate':
      return { message: 'Пожалуйста, заполните поле' };
    case 'dateOfBirth':
      return { message: 'Необходимо указать дату рождения' };
    case 'firstName':
      return { message: 'Введите имя' };
    case 'lastName':
      return { message: 'Введите фамилию' };
    case 'gender':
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
