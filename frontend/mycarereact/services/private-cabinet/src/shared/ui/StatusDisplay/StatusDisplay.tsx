import { FC } from 'react';
import { Box, Typography } from '@mui/material';
import { TStatus } from 'shared/types';

interface StatusDisplayProps {
  status: TStatus;
  colors: { backgroundColor: string; border: string; textColor: string };
}

const StatusDisplay: FC<StatusDisplayProps> = ({ status, colors }) => (
  <Box
    sx={{
      px: 2,
      py: 1,
      borderRadius: 2,
      bgcolor: colors.backgroundColor,
      border: `1px solid ${colors.border}`,
      display: 'flex',
      alignItems: 'center',
      minWidth: 120,
      minHeight: 32,
    }}
  >
    <Typography sx={{ color: colors.textColor, fontWeight: 500, fontSize: '1rem' }}>
      {status}
    </Typography>
  </Box>
);

export default StatusDisplay;
