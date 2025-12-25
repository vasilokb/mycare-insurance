import { UseControllerProps } from 'react-hook-form';
import type {
  SignUpLegalSchema,
  SignUpCredentialsSchema,
  SignUpUserInfoSchema,
  SignUpCheckCredentialsSchema,
  LogInSchema,
  SignUpSchema,
  SignUpConfirmationSchema,
  ResetPasswordSchema,
} from 'lib/validation';
import type z from 'zod';

// sign up blocks
export type TSignUpLegalForm = z.infer<typeof SignUpLegalSchema>;
export type TSignUpCredentialsForm = z.infer<typeof SignUpCredentialsSchema>;
export type TSignUpUserInfoForm = z.infer<typeof SignUpUserInfoSchema>;
export type TSignUpCheckCredentialsForm = z.infer<typeof SignUpCheckCredentialsSchema>;
export type TSignUpConfirmatinoForm = z.infer<typeof SignUpConfirmationSchema>;

// sign up and log in
export type TSignUpForm = z.infer<typeof SignUpSchema>;
export type TLogInForm = z.infer<typeof LogInSchema>;

export type TResetPasswordForm = z.infer<typeof ResetPasswordSchema>;

export interface IFormFieldProps extends UseControllerProps<TSignUpForm> {
  bg?: 'paper' | 'box' | 'default';
}
