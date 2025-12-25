import z from 'zod';

// Пароль validation
export const passwordSettingsSchema = z
  .string()
  .min(8, 'Пароль должен содержать минимум 8 символов.')
  .max(20, 'Пароль не может быть длиннее 20 символов.')
  .regex(/[a-z]+/, 'Пароль должен содержать строчную букву латиницы.')
  .regex(/[A-Z]+/, 'Пароль должен содержать прописную букву латиницы.')
  .regex(/[0-9]+/, 'Пароль должен содержать цифру.')
  .regex(/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]+/, 'Пароль должен содержать специальный символ.')
  .regex(
    /^[a-zA-Z0-9!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]+$/,
    'Пароль содержит недопустимые символы.'
  );

// Подтверждение пароля validation
export const confirmPasswordSchema = z.string();

// Complete settings schema with password confirmation
export const settingsInfoSchema = z
  .object({
    password: passwordSettingsSchema,
    confirmPassword: confirmPasswordSchema,
  })
  .refine((data) => data.password === data.confirmPassword, {
    message: 'Пароли не совпадают.',
    path: ['confirmPassword'],
  });
