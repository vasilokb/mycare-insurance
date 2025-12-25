import { TextField } from '@mui/material';
import { UseFormRegister, FieldErrors } from 'react-hook-form';
import { IForm } from 'types/types';

interface EmailFormProps {
  register: UseFormRegister<IForm>;
  errors: FieldErrors<IForm>;
}

const EmailForm = ({ register, errors }: EmailFormProps) => {
  const emailError = errors.email?.message;

  return (
    <TextField
      label='Электронная почта'
      variant='outlined'
      sx={{ mb: 2 }}
      error={!!emailError}
      helperText={emailError}
      type='email'
      {...register('email', {
        required: 'Это поле обязательное',
        pattern: {
          value: /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,4}$/i,
          message: 'Неверный формат почты',
        },
      })}
    />
  );
};

export default EmailForm;
