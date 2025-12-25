import { Checkbox } from '@mui/material';
import CheckIcon from '@mui/icons-material/Check';
import React from 'react';

export const CustomCheckbox: React.FC<React.ComponentProps<typeof Checkbox>> = (props) => {
  return (
    <Checkbox
      disableRipple
      size='small'
      icon={
        <span
          style={{
            width: 14,
            height: 14,
            borderRadius: 4,
            border: '1px solid oklch(.827 .119 306.383)',
            backgroundColor: '#f3f3f5',
            boxSizing: 'border-box',
            display: 'inline-block',
          }}
        />
      }
      checkedIcon={
        <span
          style={{
            width: 14,
            height: 14,
            borderRadius: 4,
            backgroundColor: '#000',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
          }}
        >
          <CheckIcon sx={{ fontSize: 14, color: '#fff' }} />
        </span>
      }
      sx={{ p: 0 }}
      {...props}
    />
  );
};
