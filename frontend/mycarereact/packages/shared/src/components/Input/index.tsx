import { FC, memo, ReactNode } from 'react';
import { TextField, TextFieldProps } from '@mui/material';
import { useController, UseControllerProps, useFormContext } from 'react-hook-form';

import { FORM_FIELD_LABELS } from '../../consts';
import { InputWithInfo } from './InputWithInfo';

export interface ICommonTextFieldProps extends UseControllerProps {
  slotProps?: TextFieldProps['slotProps'];
  info?: ReactNode;
  bg?: 'box' | 'default' | 'paper';
  max?: number;
  onlyUpperCase?: boolean;
  onlyNumber?: boolean;
  defaultValue?: string;
  label?: string;
}

const CommonTextField: FC<ICommonTextFieldProps> = ({
  slotProps,
  max,
  info,
  onlyUpperCase = false,
  onlyNumber = false,
  ...props
}) => {
  const isOptional = props.rules?.required === false;
  const {
    field,
    fieldState: { error, invalid },
  } = useController({ ...props, defaultValue: props?.defaultValue ?? '' });
  const formContext = useFormContext();
  const label = FORM_FIELD_LABELS[props.name] ?? props.name;

  if (isOptional && field.value === '' && formContext && invalid) {
    formContext.clearErrors(field.name);
  }

  if (!field.value && props.disabled && props.defaultValue) {
    field.value = props.defaultValue;
  }

  return (
    <TextField
      error={invalid}
      helperText={error?.message}
      value={field.value ?? ''}
      {...field}
      onChange={({ target: { value } }) => {
        let newValue = value;
        if (onlyUpperCase) newValue = newValue?.toUpperCase?.();
        if (onlyNumber) newValue = newValue.replace(/[^0-9]/g, '');
        field.onChange(newValue);
      }}
      sx={{
        width: '100%',
        '& .MuiInputBase-input:-webkit-autofill': {
          WebkitBackgroundClip: 'text',
        },
      }}
      slotProps={{
        ...slotProps,
        htmlInput: {
          ...props.rules,
          maxLength: max ?? props?.rules?.maxLength,
          type: onlyNumber ? 'number' : 'text',
          pattern: onlyNumber ? '[0-9]*' : undefined,
        },
        input: InputWithInfo({
          info,
          invalid,
          value: field.value,
          bg: props.bg,
          slotProps,
        }),
      }}
      label={label + (isOptional ? '' : ' *')}
      variant='outlined'
    />
  );
};

export default memo(CommonTextField);
