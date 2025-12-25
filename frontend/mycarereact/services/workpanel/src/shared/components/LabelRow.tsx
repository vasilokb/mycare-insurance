import { Box, Typography } from '@mui/material';
import { FC, ReactNode } from 'react';

interface IProps {
  label: string;
  value: ReactNode;
  truncate?: boolean;
}

export const LabelRow: FC<IProps> = ({ label, value, truncate }) => {
  const displayValue =
    truncate && typeof value === 'string'
      ? value.length > 15
        ? `${value.substring(0, 23)}...`
        : value.padEnd(23, ' ')
      : value;

  return (
    <Box display='flex' justifyContent='space-between'>
      <Typography sx={{ marginRight: '5px' }} fontWeight={300}>
        {label}
      </Typography>
      <Typography textAlign='right'>{displayValue}</Typography>
    </Box>
  );
};
