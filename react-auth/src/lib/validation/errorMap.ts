import type z from 'zod';

export const AuthErrorMap: z.ZodErrorMap = (error, ctx) => {
  const fieldName = error.path[0];
  switch (fieldName) {
    case 'companyName': {
      return { message: 'Введите название компании' };
    }
    case 'inn': {
      return { message: 'Введите ИНН' };
    }
    case 'firstName':
      return { message: 'Введите имя' };
    case 'lastName':
      return { message: 'Введите фамилию' };
    case 'dateOfBirth':
      return { message: 'Необходимо указать дату рождения' };
    case 'gender':
      return { message: 'Укажите гендер' };
    case 'phoneNumber': {
      return { message: 'Введите номер телефона' };
    }
    case 'personal_agreement':
      return { message: 'Необходимо дать согласие на обработку данных' };
    case 'subscribe_agreement':
      return { message: 'Необходимо дать согласие на обработку данных' };
    case 'password': {
      return {
        message: `Пароль должен быть длиной 8-20 элементов. Допустимые символы:
          строчная и прописная латиница, цифры, спецсимволы: #?!@$%^&*-_
          `,
      };
    }
    case 'repeatPassword': {
      return { message: 'Обязательно для заполнения' };
    }
    default:
      return { message: ctx.defaultError };
  }
};
