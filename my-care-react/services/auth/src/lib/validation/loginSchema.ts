import { z } from 'zod';

import { emailSchema, passwordSchema } from './fieldSchemas';

export const LogInSchema = z.object({
  email: emailSchema,
  password: passwordSchema,
});

export const ResetPasswordSchema = z
  .object({
    repeatPassword: passwordSchema,
  })
  .merge(LogInSchema);
