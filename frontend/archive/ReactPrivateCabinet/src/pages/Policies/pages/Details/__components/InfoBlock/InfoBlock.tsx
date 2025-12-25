import { Box, Typography } from '@mui/material';
import s from './InfoBlock.module.css';
import { useContext } from 'react';
import { DetailsContext } from '../../Details';

export const InfoBlock = () => {
  const { policyNumber, policyDate } = useContext(DetailsContext);
  return (
    <Box
      component="section"
      sx={{ bgcolor: 'background.paper' }}
      boxShadow={1}
      className={s.additional}
    >
      <section>
        <Typography variant="body1" sx={{ color: 'text.secondary' }}>
          Номер полиса
        </Typography>
        <Typography variant="body1" sx={{ color: 'text.primary' }}>
          № {policyNumber}
        </Typography>
      </section>
      <div>
        <Typography variant="body1" sx={{ color: 'text.secondary' }}>
          Дата создания заявки
        </Typography>
        <Typography variant="body1" sx={{ color: 'text.primary' }}>
          {policyDate}
        </Typography>
      </div>
    </Box>
  );
};
