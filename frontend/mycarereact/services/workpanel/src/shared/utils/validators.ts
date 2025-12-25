import { RegisterOptions } from 'react-hook-form';
import { IForm } from '../../types/types';

export const validatePasswordHasAllTypes = (value: string): string | true => {
  const hasDigit = /[0-9]/.test(value);
  const hasLower = /[a-z]/.test(value);
  const hasUpper = /[A-Z]/.test(value);
  const hasSpecial = /[#?!@$%^&*-_]/.test(value);

  if (!hasDigit || !hasLower || !hasUpper || !hasSpecial) {
    return 'Неверный формат. Допустимы латинские буквы, цифры и спецсимволы (a-zA-Z0-9#?!@$%^&*-_) без пробелов.';
  }
  return true;
};

export const passwordValidationRules: RegisterOptions<IForm, "password"> = {
  required: 'Поле не может быть пустым. Пожалуйста, введите пароль.',
  minLength: {
    value: 8,
    message: 'Пароль должен содержать минимум 8 символов.',
  },
  pattern: {
    value: /^[a-zA-Z0-9#?!$)@$%^&*-_]+$/,
    message:
      'Пароль может содержать только буквы (a-zA-Z), цифры (0-9) и символы (#?!@$%^&*-_) без пробелов.',
  },
  validate: {
    hasAllTypes: validatePasswordHasAllTypes,
  },
};

export const emailValidationRules: RegisterOptions<IForm, "email"> = {
  required: 'Поле не может быть пустым. Введите email.',
  pattern: {
    value: /^(?=.{2,255}@.{2,255}$)([a-zA-Z0-9_.\-~]{2,255})@(?=.{2,255}$)(?!.*\.\.)([a-zA-Z0-9]+(\.[a-zA-Z0-9]+)+)$/,
    message: 'Недопустимый формат. Email должен содержать символ @ и доменное имя.',
  },
};
