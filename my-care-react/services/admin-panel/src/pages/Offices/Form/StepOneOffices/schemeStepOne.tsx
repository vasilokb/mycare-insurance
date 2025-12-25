import { z } from 'zod';

const schemaEmail = z
  .string({
    required_error: 'Пожалуйста, заполните поле',
  })
  .min(2, 'Именная часть должна содержать минимум 2 символа')
  .max(64, 'Именная часть должна содержать максимум 64 символа')
  .regex(/^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,63}$/, 'Некорректный формат email')
  .refine(
    (value) => {
      const [localPart, domainPart] = value.split('@');

      // Проверяем, что domainPart существует и что он не пустой
      if (!domainPart || domainPart.length < 2) return false;

      return (
        localPart.length >= 2 && // Изменено на 2 символа
        localPart.length <= 64 &&
        domainPart.length >= 2 &&
        domainPart.length <= 63 &&
        !domainPart.startsWith('.') &&
        !domainPart.endsWith('.') &&
        !domainPart.includes('..') &&
        (localPart.match(/[.]/g) || []).length <= 1
      );
    },
    {
      message: 'Некорректный формат email',
    }
  );

export const schemeStepOneOffice = z.object({
  city_id: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
  officeName: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .max(255, 'Максимальная длина поля - 255 символов'),
  phoneNumber: z
    .string({
      required_error: 'Пожалуйста, заполните поле',
    })
    .regex(
      /^\+7\(\d{3}\)\d{3}-\d{2}-\d{2}$/,
      'Формат ввода номера телефона должен соответствовать маске +7(XXX)XXX-XX-XX'
    ),
  email: schemaEmail,
  photoUrl: z.string({
    required_error: 'Пожалуйста, заполните поле',
  }),
});
