import { FC, memo } from 'react';
import { Box, Grid, Typography } from '@mui/material';
import InsertDriveFileIcon from '@mui/icons-material/InsertDriveFile';
import HandshakeIcon from '@mui/icons-material/Handshake';
import ContactPageIcon from '@mui/icons-material/ContactPage';

import { Card } from '@packages/shared/src/components';

const InformationConstructionsInstallationWorks: FC = () => {
  return (
    <Grid container flexDirection='column' gap={2} spacing={2} sx={{ mx: 'auto', mt: 2 }}>
      <Grid>
        <Card>
          Комплексный страховой продукт позволяет застраховать объект по типам риска страхования:
          <span style={{ fontWeight: 'bold' }}> Базовый, Полный и Максимальный</span>.
        </Card>
      </Grid>
      <Card>
        <Typography variant='h5'>Что входит в тип риска страхования Базовый?</Typography>
        <Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия.
        </Typography>
      </Card>
      <Card>
        <Typography variant='h5'>Что входит в тип риска страхования Полный? </Typography>
        <Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия, противоправных действий 3 лиц.
        </Typography>
      </Card>
      <Card>
        <Typography variant='h5'>Что входит в тип риска страхования Максимальный? </Typography>
        <Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия, противоправных действий 3 лиц, аварий, столкновений и (или) удара
        </Typography>
      </Card>
      <Card>
        <Typography variant='h5' component='h5' sx={{ mb: 2 }}>
          Преимущества
        </Typography>
        <Box sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
          <InsertDriveFileIcon color='primary' fontSize='large' />
          <Typography variant='body1' gutterBottom>
            Надежная финансовая защита
          </Typography>
        </Box>
        <Box sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
          <HandshakeIcon color='primary' fontSize='large' />
          <Typography variant='body1' gutterBottom>
            Индивидуальный подход
          </Typography>
        </Box>
        <Box sx={{ display: 'flex', gap: 1, alignItems: 'center' }}>
          <ContactPageIcon color='primary' fontSize='large' />
          <Typography variant='body1' gutterBottom>
            Высокое качество урегулирования
          </Typography>
        </Box>
      </Card>
    </Grid>
  );
};

export default memo(InformationConstructionsInstallationWorks);
