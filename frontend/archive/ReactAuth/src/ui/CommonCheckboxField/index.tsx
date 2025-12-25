import { FC, memo, ReactNode } from 'react';
import { FormControlLabel, Checkbox, Typography } from '@mui/material';
import { useController } from 'react-hook-form';

import { IFormFieldProps, TSignUpForm } from 'types/form.types';

import s from './CommonCheckboxField.module.scss';

interface IProps extends IFormFieldProps {
  value: keyof TSignUpForm;
  label: ReactNode;
  fontSize?: 'small' | 'medium';
  onChange?: (checked: boolean) => void;
  checked?: boolean;
}

const CommonCheckboxField: FC<IProps> = ({
  fontSize = 'small',
  checked,
  onChange,
  label,
  value,
  ...props
}) => {
  const controller = useController(props);

  return (
    <>
      <FormControlLabel
        {...controller?.field}
        className={s.checkbox}
        control={
          <Checkbox
            value={value}
            checked={checked ?? Boolean(controller.field.value)}
            onChange={(_, checked) => {
              controller?.field.onChange(checked);
              onChange?.(checked);
            }}
          />
        }
        label={
          <Typography textAlign="left" fontSize={fontSize === 'small' ? 14 : 16}>
            {label}
          </Typography>
        }
      />
      {controller?.fieldState?.error && (
        <span className={s.error}>{controller?.fieldState?.error?.message}</span>
      )}
    </>
  );
};

export default memo(CommonCheckboxField);
