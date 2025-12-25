import { schemeStepOneEmployee } from 'pages/Employees/components/Form/StepOneEmployee/schemeStepOne';
import { schemeStepTwoEmployee } from 'pages/Employees/components/Form/StepTwoEmployee/schemeStepTwo';

export const EmployeeScheme = schemeStepOneEmployee
  .merge(schemeStepTwoEmployee)
  .refine((value) => value.password === value.repeatPassword, {
    message: 'Пароли не совпадают',
    path: ['repeatPassword'],
  })
  .refine((value) => value.password !== value.email, {
    message: 'Пароль не соответствует требованиям безопасности',
    path: ['password'],
  });
