import { FC, memo, ReactNode } from 'react';
import { FormControlLabel, Checkbox as MuiCheckbox, Typography } from '@mui/material';
import { useController, UseControllerProps } from 'react-hook-form';
import './Checkbox.css';

export interface ICheckboxProps extends UseControllerProps {
  label: ReactNode;
  fontSize?: 'small' | 'medium';
  onChange?: (checked: boolean) => void;
  checked?: boolean;
}

const Checkbox: FC<ICheckboxProps> = ({
  fontSize = 'small',
  checked,
  onChange,
  label,
  ...props
}) => {
  const controller = useController(props);

  return (
    <>
      <FormControlLabel
        {...controller?.field}
        className='ui-component-checkbox-checkbox'
        control={
          <MuiCheckbox
            checked={checked ?? Boolean(controller.field.value)}
            onChange={(_, checked) => {
              controller?.field.onChange(checked);
              onChange?.(checked);
            }}
          />
        }
        label={
          <Typography textAlign='left' fontSize={fontSize === 'small' ? 14 : 16}>
            {label}
          </Typography>
        }
      />
      {controller?.fieldState?.error && (
        <span className='ui-component-checkbox-error'>
          {controller?.fieldState?.error?.message}
        </span>
      )}
    </>
  );
};

export default memo(Checkbox);
