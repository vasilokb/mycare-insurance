import { Box, Container, Typography } from '@mui/material';
import styles from './TypesOfInsurance.module.scss';
import { PrivateClient } from './components/PrivateClient/PrivateClient';

export const TypesOfInsurance = () => {
  return (
    <Container sx={{ pt: 7 }}>
      <Box className={styles.container} sx={{ width: '100%', paddingBottom: '40px' }}>
        <Box className={styles.contantWrapper} sx={{ width: '100%' }}>
          <Typography component='h3' variant='h4_host' mb={5}>
            Виды страхования
          </Typography>
          <PrivateClient />
        </Box>
      </Box>
    </Container>
  );
};
