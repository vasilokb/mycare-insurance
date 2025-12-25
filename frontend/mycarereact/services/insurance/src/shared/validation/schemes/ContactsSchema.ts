import z from 'zod';

export const ContactsSchema = z.object({
  phoneNumber: z
    .string()
    .regex(/^\+7\([\d]{3}\)[\d]{3}-[\d]{2}-[\d]{2}$/, 'Некорректный номер телефона'),
  email: z
    .string({ required_error: 'Введите адрес электронной почты' })
    .max(127, 'Количество символов больше 127')
    .email('Некорректное значение')
    .regex(/s/, '')
    .regex(/\@[a-z]{2,63}\./i, 'Доменная часть не должна превышать 63 символов'),
});
