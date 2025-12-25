
export const validateEmail = (email: string, forRegistration = false): string | undefined => {
  if (!email) {
    return forRegistration
      ? 'Поле обязательно для заполнения. Введите адрес электронной почты.'
      : 'Поле не может быть пустым. Введите email.';
  }

  if (!email.includes('@')) {
    return forRegistration
      ? 'Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.'
      : 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  const parts = email.split('@');
  if (parts.length !== 2) {
    return forRegistration
      ? 'Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.'
      : 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  const [localPart, domainPart] = parts;

  if (localPart.length < 2 || localPart.length > 255) {
    return forRegistration
      ? 'Недопустимый формат. Именная часть должна быть от 2 до 255 символов.'
      : 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  const localForbiddenRegex = /[\s\u0400-\u04FF!#$%&()*+,\/:;<=>?@\[\]^_{|}"`]/;
  if (localForbiddenRegex.test(localPart)) {
    return forRegistration
      ? 'Недопустимый формат. Используйте латинские буквы, цифры и допустимые символы (_ . - ~).'
      : 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  const localValidRegex = /^[a-zA-Z0-9_.~-]+$/;
  if (!localValidRegex.test(localPart)) {
    return forRegistration
      ? 'Недопустимый формат. Именная часть содержит недопустимые символы.'
      : 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  if (domainPart.length < 2 || domainPart.length > 255) {
    return 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  if (!domainPart.includes('.')) {
    return 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  if (domainPart.startsWith('.') || domainPart.endsWith('.')) {
    return 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  if (domainPart.includes('..')) {
    return 'Недопустимый формат. Email должен содержать символ @ и доменное имя.';
  }

  const domainValidRegex = /^[a-zA-Z0-9.]+$/;
  if (!domainValidRegex.test(domainPart)) {
    return 'Недопустимый формат. Используйте латинские буквы, цифры, точку и символ @.';
  }

  return undefined;
};

export const validatePassword = (password: string, forRegistration = false): string | undefined => {
  if (!password) {
    return 'Поле обязательно для заполнения. Пожалуйста, введите значение.';
  }

  if (password.length < 8 || password.length > 20) {
    return 'Неверный формат. Допустимы латинские буквы, цифры и спецсимволы (a-zA-Z0-9#?!@$%^&*-_) без пробелов.';
  }

  const forbiddenRegex = /[\s\u0400-\u04FF\t\n\r]/;
  if (forbiddenRegex.test(password)) {
    return 'Неверный формат. Допустимы латинские буквы, цифры и спецсимволы (a-zA-Z0-9#?!@$%^&*-_) без пробелов.';
  }

  const validRegex = /^[a-zA-Z0-9#?!@$%^&*_-]+$/;
  if (!validRegex.test(password)) {
    return 'Неверный формат. Допустимы латинские буквы, цифры и спецсимволы (a-zA-Z0-9#?!@$%^&*-_) без пробелов.';
  }

  const hasDigit = /\d/.test(password);
  const hasLowercase = /[a-z]/.test(password);
  const hasUppercase = /[A-Z]/.test(password);
  const hasSpecialChar = /[#?!@$%^&*_-]/.test(password);

  if (!hasDigit || !hasLowercase || !hasUppercase || !hasSpecialChar) {
    return 'Пароль должен содержать буквы, цифру и спецсимволы (a-zA-Z0-9#?!@$%\^&*-_) без пробелов.';
  }

  return undefined;
};

export const validate2FACode = (code: string): string | undefined => {
  if (!code) return 'Поле обязательно для заполнения';
  const digitsOnly = code.replace(/\s/g, '');
  if (digitsOnly.length !== 6) return 'Код должен содержать 6 цифр';
  if (!/^\d{6}$/.test(digitsOnly)) return 'Код должен содержать только цифры';
  return undefined;
};

export const validatePhone10 = (value: string): string | undefined => {
  if (!value) return 'Поле обязательно для заполнения. Пожалуйста, введите номер.';
  const digits = value.replace(/\D/g, '');
  if (digits.length !== 10)
    return 'Неверный формат номера. Введите ровно 10 цифр без пробелов и символов: только цифры от 0 до 9.';
  return undefined;
};

export const validateNameCyrillic = (value: string, required = true): string | undefined => {
  if (!value) {
    return required ? 'Поле обязательно для заполнения. Пожалуйста, введите имя.' : undefined;
  }
  if (value.length < 1 || value.length > 40)
    return 'Введите корректное имя, используя кириллицу, пробелы и дефисы.';
  const forbidden = /[^а-яА-Я\-\sёЁ]/;
  if (forbidden.test(value))
    return 'Введите корректное имя, используя кириллицу, пробелы и дефисы.';
  if (!/^[А-ЯЁ][а-яё\-\s]*$/.test(value))
    return 'Введите корректное имя, первая буква должна быть заглавной.';
  if (/ {2,}/.test(value) || /-{2,}/.test(value) || /[\s-]{2,}/.test(value))
    return 'Введите корректное имя, без повторяющихся пробелов или дефисов.';
  return undefined;
};


export default {
  validateEmail,
  validatePassword,
  validate2FACode,
  validatePhone10,
  validateNameCyrillic,
};
