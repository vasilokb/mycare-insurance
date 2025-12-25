import React from 'react';
import { FormControl, InputLabel, Select, MenuItem, Typography } from '@mui/material';
import { SelectFieldProps } from '../../types';

const CustomSelect: React.FC<SelectFieldProps> = ({
  label,
  value,
  onChange,
  options,
  width = '100%',
  typographyProps = {
    fontSize: '0.9375rem', // 15px
    fontWeight: 400,
    color: '#606A7D',
    fontFamily: 'Open Sans, sans-serif',
  },
  menuItemProps,
  selectProps,
  ...rest
}) => {
  // Убедитесь, что значение существует в options
  const isValidValue = options.some((option) => option.value === value);
  const displayValue = isValidValue ? value : options[0]?.value || '';

  return (
    <FormControl sx={{ width }} {...rest}>
      <InputLabel>{label}</InputLabel>
      <Select label={label} value={displayValue} onChange={onChange} fullWidth {...selectProps}>
        {options.map((option) => (
          <MenuItem key={option.value} value={option.value} {...menuItemProps}>
            {option.customComponent || (
              <Typography {...typographyProps} sx={{ fontFamily: 'Open Sans, sans-serif' }}>
                {option.label}
              </Typography>
            )}
          </MenuItem>
        ))}
      </Select>
    </FormControl>
  );
};

export default CustomSelect;
