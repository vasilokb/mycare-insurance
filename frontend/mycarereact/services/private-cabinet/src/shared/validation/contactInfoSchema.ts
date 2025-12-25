import z from 'zod';

// ============ CONTACT INFO SCHEMAS ============

// Телефон (Phone) validation - 10 digits
export const phoneSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Пожалуйста, введите номер.')
  .refine(
    (val) => {
      const digitsOnly = val.replace(/\D/g, '');
      const digitsWithoutPrefix = digitsOnly.startsWith('7') ? digitsOnly.slice(1) : digitsOnly;
      return digitsWithoutPrefix.length === 10;
    },
    {
      message:
        'Неверный формат номера. Введите ровно 10 цифр без пробелов и символов: только цифры от 0 до 9.',
    }
  );

// Email validation
export const emailContactSchema = z
  .string()
  .min(1, 'Поле обязательно для заполнения. Введите адрес электронной почты.')
  .email('Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.')
  .regex(
    /^[a-zA-Z0-9._~-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/,
    'Недопустимый формат. Email должен содержать символ @ и доменное имя.'
  )
  .refine(
    (val) => {
      const [localPart] = val.split('@');
      return localPart && localPart.length >= 2 && localPart.length <= 255;
    },
    {
      message: 'Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.',
    }
  )
  .refine(
    (val) => {
      const [, domainPart] = val.split('@');
      return domainPart && domainPart.length >= 2 && domainPart.length <= 255;
    },
    {
      message: 'Недопустимый формат. Email должен содержать символ @ и доменное имя.',
    }
  )
  .refine((val) => !/[а-яА-ЯёЁ]/.test(val), {
    message: 'Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.',
  })
  .refine((val) => !/\s/.test(val), {
    message: 'Недопустимый формат. Используйте латинские буквы, цифры, символы @ и точку.',
  });

// Complete contact info schema
export const contactInfoSchema = z.object({
  workEmail: emailContactSchema,
  departmentEmail: emailContactSchema,
  personalPhone: phoneSchema,
  workPhone: phoneSchema,
  departmentPhone: phoneSchema,
  emergencyPhone: phoneSchema,
});
