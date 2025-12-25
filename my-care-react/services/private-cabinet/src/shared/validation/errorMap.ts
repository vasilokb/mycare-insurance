import type z from 'zod';

export const AuthErrorMap: z.ZodErrorMap = (error) => {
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
      return { message: 'Укажите пол' };
    case 'position':
      return { message: 'Укажите Вашу должность' };
    case 'phoneNumber': {
      return { message: 'Введите номер телефона' };
    }
    case 'phones': {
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
      return { message: 'Обязательно для заполнения' };
  }
};

export const DocumentErrorMap: z.ZodErrorMap = (issue) => {
  const fieldName = issue.path[0];

  switch (fieldName) {
    case 'birthDate': {
      return { message: '' };
    }
    case 'documentSeries': {
      return { message: 'Введите серию документа' };
    }
    case 'documentNumber': {
      return { message: 'Введите номер документа' };
    }
    case 'issuedDate': {
      return { message: 'Укажите дату выдачи' };
    }
    case 'expirationDate': {
      return { message: 'Укажите срок действия' };
    }
    default: {
      return { message: 'Необходимо к заполнению' };
    }
  }
};
