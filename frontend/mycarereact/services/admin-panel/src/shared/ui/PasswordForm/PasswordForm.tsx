import {
  FormControl,
  IconButton,
  InputAdornment,
  InputLabel,
  OutlinedInput,
  FormHelperText,
} from '@mui/material';
import Visibility from '@mui/icons-material/Visibility';
import VisibilityOff from '@mui/icons-material/VisibilityOff';
import { useState } from 'react';
import { UseFormRegister, FieldErrors } from 'react-hook-form';
import { IForm } from 'types/types';

interface PasswordFormProps {
  register: UseFormRegister<IForm>;
  errors: FieldErrors<IForm>;
}

const PasswordForm = ({ register, errors }: PasswordFormProps) => {
  const [showPassword, setShowPassword] = useState(false);

  const handleClickShowPassword = () => setShowPassword((show) => !show);

  const passwordError = errors.password?.message;

  return (
    <FormControl sx={{ mb: 2, width: '211px' }} variant='outlined' error={!!passwordError}>
      <InputLabel htmlFor='outlined-adornment-password'>Пароль</InputLabel>
      <OutlinedInput
        id='outlined-adornment-password'
        type={showPassword ? 'text' : 'password'}
        {...register('password', {
          required: 'Это поле обязательное',
        })}
        endAdornment={
          <InputAdornment position='end'>
            <IconButton
              aria-label={showPassword ? 'hide the password' : 'display the password'}
              onClick={handleClickShowPassword}
              edge='end'
            >
              {showPassword ? <VisibilityOff /> : <Visibility />}
            </IconButton>
          </InputAdornment>
        }
        label='Password'
      />
      {passwordError && <FormHelperText>{passwordError}</FormHelperText>}
    </FormControl>
  );
};

export default PasswordForm;
