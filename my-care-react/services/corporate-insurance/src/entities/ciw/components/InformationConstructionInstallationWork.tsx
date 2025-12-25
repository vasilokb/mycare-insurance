import { FC, memo } from 'react';
import { Box, Grid, Typography } from '@mui/material';
import InsertDriveFileIcon from '@mui/icons-material/InsertDriveFile';
import HandshakeIcon from '@mui/icons-material/Handshake';
import ContactPageIcon from '@mui/icons-material/ContactPage';

import { Card } from 'shared/ui';

const InformationConstructionsInstallationWorks: FC = () => {
  return (
    <Grid container spacing={3} sx={{ mt: 4 }}>
      <Card>
        Комплексный страховой продукт позволяет застраховать объект по типам риска страхования:
        <span style={{ fontWeight: 'bold' }}> Базовый, Полный и Максимальный</span>.
      </Card>
      <Card title="Что входит в тип риска страхования Базовый? ">
        Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
        стихийного бедствия.
      </Card>
      <Card title="Что входит в тип риска страхования Полный? ">
        Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
        стихийного бедствия, противоправных действий 3 лиц.
      </Card>
      <Card title="Что входит в тип риска страхования Максимальный? ">
        Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
        стихийного бедствия, противоправных действий 3 лиц, аварий, столкновений и (или) удара
      </Card>
      <Card xs={12}>
        <Typography variant="h5" component="h5" sx={{ mb: 2 }}>
          Преимущества
        </Typography>
        <Box sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
          <InsertDriveFileIcon color="primary" fontSize="large" />
          <Typography variant="body1" gutterBottom>
            Надежная финансовая защита
          </Typography>
        </Box>
        <Box sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
          <HandshakeIcon color="primary" fontSize="large" />
          <Typography variant="body1" gutterBottom>
            Индивидуальный подход
          </Typography>
        </Box>
        <Box sx={{ display: 'flex', gap: 1, alignItems: 'center' }}>
          <ContactPageIcon color="primary" fontSize="large" />
          <Typography variant="body1" gutterBottom>
            Высокое качество урегулирования
          </Typography>
        </Box>
      </Card>
    </Grid>
  );
};

export default memo(InformationConstructionsInstallationWorks);
