import { TUserContactsForm, Field, InputField, TUserInfoForm } from 'entities/user/types';

export const userAdminApiUrl = 'http://172.17.1.36:8765/api/v1/user-service/';

export const getDefaultValues = (localUser: TUserContactsForm) => ({
  email: localUser?.email,
  phones: localUser?.phone,
});

export const fields: Field[] = [
  {
    name: 'addressPost.country',
    label: 'Введите название вашей страны корректно.',
    isNumber: false,
  },
  { name: 'addressPost.district', label: 'Введите ваш район корректно.', isNumber: false },
  { name: 'addressPost.city', label: 'Введите ваш город корректно.', isNumber: false },
  {
    name: 'addressPost.street',
    label:
      'Неверный формат. Введите название улицы, используя буквы кириллицы, цифры от 0 до 9 и дефис.',
    isNumber: false,
  },
  {
    name: 'addressPost.house',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
  {
    name: 'addressPost.porch',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
  {
    name: 'addressPost.apartment',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
  {
    name: 'addressRegistration.country',
    label: 'Введите название вашей страны корректно.',
    isNumber: false,
  },
  { name: 'addressRegistration.district', label: 'Введите ваш район корректно.', isNumber: false },
  { name: 'addressRegistration.city', label: 'Введите ваш город корректно.', isNumber: false },
  {
    name: 'addressRegistration.street',
    label:
      'Неверный формат. Введите название улицы, используя буквы кириллицы, цифры от 0 до 9 и дефис.',
    isNumber: false,
  },
  {
    name: 'addressRegistration.house',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
  {
    name: 'addressRegistration.porch',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
  {
    name: 'addressRegistration.apartment',
    label: 'Неверный формат. Введите номер, используя буквы кириллицы и цифры от 0 до 9.',
    isNumber: true,
  },
];

export const inputFields: InputField[] = [
  { name: 'firstName', required: true },
  { name: 'lastName', required: true },
  { name: 'middleName', required: false },
];

export const defaultErrorMessages: Partial<Record<keyof TUserInfoForm, string>> = {
  firstName: 'Введите корректное имя, используя кириллицу, пробелы и дефисы.',
  lastName: 'Введите корректную фамилию, используя кириллицу, пробелы и дефисы.',
  middleName: 'Введите корректное отчество, используя кириллицу, пробелы и дефисы.',
};

export const optionalFieldsPost = [
  'addressPost.street',
  'addressPost.house',
  'addressPost.porch',
  'addressPost.apartment',
];

export const optionalFieldsRegistration = [
  'addressRegistration.street',
  'addressRegistration.house',
  'addressRegistration.porch',
  'addressRegistration.apartment',
];
