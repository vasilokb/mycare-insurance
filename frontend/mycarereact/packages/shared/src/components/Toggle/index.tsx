import { FC, memo, ReactNode } from 'react';
import { SxProps, Theme, ToggleButton, Typography } from '@mui/material';
import { FieldError } from 'react-hook-form';

import { useThemeMode } from '../../providers';

import './Toggle.css';

type TValue = number | string;

interface IOption {
  value: TValue;
  label: ReactNode;
}

export interface IToggleProps {
  value: TValue;
  setValue: (value: TValue) => void;
  options: IOption[];
  sx?: SxProps<Theme>;
  error?: FieldError;
}

const Toggle: FC<IToggleProps> = ({ options: initValues, setValue, value, sx, error }) => {
  const isLight = useThemeMode().mode === 'light';

  return (
    <div>
      {initValues.map((item) => (
        <ToggleButton
          key={item.value}
          sx={sx}
          defaultValue={value ?? initValues[0]?.value}
          selected={item.value === value}
          classes={{ selected: isLight ? 'ui-component-toggle-selected' : '' }}
          onClick={() => setValue(item.value)}
          value={item.value}
        >
          {item.label}
        </ToggleButton>
      ))}
      <Typography color='error' fontSize={12}>
        {error?.message}
      </Typography>
    </div>
  );
};

export default memo(Toggle);
