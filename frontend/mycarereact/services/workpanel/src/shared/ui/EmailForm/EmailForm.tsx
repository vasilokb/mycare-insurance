import { TextField, FormControl, FormHelperText, Box } from '@mui/material';
import { UseFormRegister, FieldErrors } from 'react-hook-form';
import { IForm } from '../../../types/types';
import { useState } from 'react';
import { emailValidationRules } from '../../utils/validators';

interface EmailFormProps {
  register: UseFormRegister<IForm>;
  errors: FieldErrors<IForm>;
}

const EmailForm = ({ register, errors }: EmailFormProps) => {
  const [focused, setFocused] = useState(false);
  const emailError = errors.email?.message;

  const getHelperText = () => {
    if (emailError) return emailError;
    if (focused) return 'Введите email, указанный при создании аккаунта.';
    return null;
  };

  const helperText = getHelperText();

  const { onBlur: rhfOnBlur, ...registerRest } = register('email', emailValidationRules);

  return (
    <FormControl fullWidth variant='outlined' sx={{ mb: 3 }}>
      <TextField
        label='E-mail'
        variant='outlined'
        slotProps={{
          inputLabel: {
            shrink: true,
            sx: {
              left: 0,
              transformOrigin: 'left top',
              marginLeft: '-12px',
              color: 'black',
              fontSize: '18px',
              fontWeight: 500,
              position: 'relative',
            },
          },
        }}
        onFocus={() => setFocused(true)}
        onBlur={(e) => {
          rhfOnBlur?.(e);
          setFocused(false);
        }}
        sx={{
          '& .MuiOutlinedInput-root': {
            borderRadius: '10px',
            overflow: 'hidden',
          },
          '& .MuiInputBase-input': {
            color: 'black',
            backgroundColor: '#f0f0f0',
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
          '&.Mui-error .MuiOutlinedInput-notchedOutline': {
            border: '1px solid transparent',
            borderRadius: '10px',
          },
        }}
        error={!!emailError}
        type='email'
        {...registerRest}
      />
      <Box sx={{ height: '20px', minHeight: '20px' }}>
        {helperText && (
          <FormHelperText
            sx={{
              color: emailError ? 'red' : 'green',
              minHeight: '0.8em',
              fontWeight: 500,
              whiteSpace: 'normal',
              wordWrap: 'break-word',
              maxWidth: '100%',
              lineHeight: 1.2,
              display: '-webkit-box',
              WebkitLineClamp: 2,
              WebkitBoxOrient: 'vertical',
              overflow: 'hidden',
            }}
          >
            {helperText}
          </FormHelperText>
        )}
      </Box>
    </FormControl>
  );
};

export default EmailForm;
