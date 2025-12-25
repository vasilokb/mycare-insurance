import Grid from '@mui/material/Grid';
import { Box, Container } from '@mui/material';
import Typography from '@mui/material/Typography';
import InsertDriveFileIcon from '@mui/icons-material/InsertDriveFile';
import HandshakeIcon from '@mui/icons-material/Handshake';
import ContactPageIcon from '@mui/icons-material/ContactPage';
import styles from '../../../components/RiskTabs/TabElem.module.scss';

export const InformationConstructionsInstallationWorks = () => {
  return (
    <Grid container={true} spacing={3} sx={{ mt: 4 }}>
      <Grid item={true} xs={6}>
        <Container className={styles.itemBackground}>
          Комплексный страховой продукт позволяет застраховать объект по типам риска страхования:
          <Box component="span" sx={{ fontWeight: 'bold' }}>
            {' '}
            Базовый
          </Box>
          ,{' '}
          <Box component="span" sx={{ fontWeight: 'bold' }}>
            Полный
          </Box>{' '}
          и{' '}
          <Box component="span" sx={{ fontWeight: 'bold' }}>
            Максимальный
          </Box>
          .
        </Container>
      </Grid>
      <Grid item={true} xs={6}>
        <Container className={styles.itemBackground}>
          <Typography variant="h6" component="h6">
            Что входит в тип риска страхования Базовый?{' '}
          </Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия.
        </Container>
      </Grid>
      <Grid item={true} xs={6}>
        <Container className={styles.itemBackground}>
          <Typography variant="h6" component="h6">
            Что входит в тип риска страхования Полный?
          </Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия, противоправных действий 3 лиц
        </Container>
      </Grid>
      <Grid item={true} xs={6}>
        <Container className={styles.itemBackground}>
          <Typography variant="h6" component="h6">
            Что входит в тип риска страхования Максимальный?
          </Typography>
          Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или)
          стихийного бедствия, противоправных действий 3 лиц, аварий, столкновений и (или) удара
        </Container>
      </Grid>
      <Grid item={true} xs={12}>
        <Container className={styles.itemBackground}>
          <Typography variant="h5" component="h5" sx={{ mb: 2 }}>
            Преимущества
          </Typography>
          <Box component="div" sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
            <InsertDriveFileIcon color="primary" fontSize="large" />
            <Typography variant="body1" gutterBottom={true}>
              Надежная финансовая защита
            </Typography>
          </Box>
          <Box component="div" sx={{ display: 'flex', gap: 1, mb: 1, alignItems: 'center' }}>
            <HandshakeIcon color="primary" fontSize="large" />
            <Typography variant="body1" gutterBottom={true}>
              Индивидуальный подход
            </Typography>
          </Box>
          <Box component="div" sx={{ display: 'flex', gap: 1, alignItems: 'center' }}>
            <ContactPageIcon color="primary" fontSize="large" />
            <Typography variant="body1" gutterBottom={true}>
              Высокое качество урегулирования
            </Typography>
          </Box>
        </Container>
      </Grid>
    </Grid>
  );
};
