import z from 'zod';

export const ContactsSchema = z.object({
  phoneNumber: z
    .string({ required_error: 'Пожалуйста, введите данные' })
    .regex(/^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/, 'Некорректный номер телефона'),
  email: z
    .string({ required_error: 'Введите адрес электронной почты' })
    .max(127, 'Количество символов больше 127')
    .regex(
      /^(?!\.)[a-zA-Z0-9_.-]{2,30}@[a-zA-Z0-9.]+\.[a-zA-Z]{2,}$/,
      'Разрешен ввод кириллицы и цифр'
    ),
});
