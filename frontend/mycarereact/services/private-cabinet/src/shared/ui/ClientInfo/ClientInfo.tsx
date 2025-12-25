import { FC } from 'react';
import { Box, Typography } from '@mui/material';

interface ClientInfoProps {
  organizationName: string;
}

const ClientInfo: FC<ClientInfoProps> = ({ organizationName }) => (
  <Box>
    <Typography
      variant='h6'
      sx={{ color: '#111827', fontWeight: 500, fontSize: '1.1rem', lineHeight: 1.3 }}
    >
      Подробная информация о клиенте
    </Typography>
    <Typography variant='body2' sx={{ mt: 0.5, color: '#6b7280', fontSize: '0.95rem' }}>
      {organizationName}
    </Typography>
  </Box>
);

export default ClientInfo;
