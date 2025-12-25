import {
  FormControl,
  IconButton,
  InputAdornment,
  InputLabel,
  OutlinedInput,
  FormHelperText,
  Box,
} from '@mui/material';
import Visibility from '@mui/icons-material/Visibility';
import VisibilityOff from '@mui/icons-material/VisibilityOff';
import { useState } from 'react';
import { UseFormRegister, FieldErrors } from 'react-hook-form';
import { IForm } from '../../../types/types';
import { passwordValidationRules } from '../../utils/validators';

interface PasswordFormProps {
  register: UseFormRegister<IForm>;
  errors: FieldErrors<IForm>;
}

const PasswordForm = ({ register, errors }: PasswordFormProps) => {
  const [showPassword, setShowPassword] = useState(false);
  const [focused, setFocused] = useState(false);

  const handleClickShowPassword = () => setShowPassword((show) => !show);

  const passwordError = errors.password?.message;

  const { onBlur: rhfOnBlur, ...registerRest } = register('password', passwordValidationRules);

  const helperText = passwordError
    ? passwordError
    : focused
      ? 'Введите пароль.'
      : null;

  return (
    <FormControl
      fullWidth
      variant='outlined'
      error={!!passwordError}
      sx={{
        mb: 4,
        width: '100%',
        '& .MuiOutlinedInput-root': {
          borderRadius: '10px',
          overflow: 'hidden',
          backgroundColor: '#f0f0f0',
          color: 'black',
        },
        '& .MuiOutlinedInput-notchedOutline': {
          border: '1px solid transparent',
          borderRadius: '10px',
        },
        '& .MuiOutlinedInput-notchedOutline legend': {
          width: 0,
          padding: 0,
          margin: 0,
        },
        '&:hover .MuiOutlinedInput-notchedOutline': {
          border: '1px solid transparent',
          borderRadius: '10px',
        },
        '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
          border: '1px solid transparent',
          borderRadius: '10px',
        },
        '& .MuiInputBase-input': {
          color: 'black',
          backgroundColor: 'transparent',
        },
      }}
    >
      <InputLabel
        htmlFor='outlined-adornment-password'
        shrink={true}
        sx={{
          left: 0,
          transformOrigin: 'left top',
          marginLeft: '-12px',
          color: 'black',
          fontSize: '18px',
          fontWeight: 500,
          position: 'relative',
        }}
      >
        Пароль
      </InputLabel>
      <OutlinedInput
        id='outlined-adornment-password'
        type={showPassword ? 'text' : 'password'}
        onFocus={(e) => {
          setFocused(true);
        }}
        onBlur={(e) => {
          rhfOnBlur?.(e);
          setFocused(false);
        }}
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
        {...registerRest}
      />
      <Box sx={{ height: '20px', minHeight: '20px' }}>
        {helperText && (
          <FormHelperText
            sx={{
              color: passwordError ? 'red' : 'green',
              fontWeight: 500,
              lineHeight: 1.2,
            }}
          >
            {helperText}
          </FormHelperText>
        )}
      </Box>
    </FormControl>
  );
};

export default PasswordForm;
