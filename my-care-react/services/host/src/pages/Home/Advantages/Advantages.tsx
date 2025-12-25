import React from 'react';
import { Typography, Grid, Container, Divider, Box } from '@mui/material';
import { styled } from '@mui/system';
import { CheckCircleOutline, Groups3Outlined, PaidOutlined } from '@mui/icons-material';
import styles from './styles.module.scss';

const ContainerStyled = styled(Container)({
  padding: '20px',
  backgroundColor: 'background.default',
  textAlign: 'center',
  maxHeight: '1000px',
});

const Icon = styled(CheckCircleOutline)({
  fontSize: '4rem',
});

const Groups3Icon = styled(Groups3Outlined)({
  fontSize: '4rem',
});

const PaidIcon = styled(PaidOutlined)({
  fontSize: '4rem',
});

export const Advantages: React.FC = () => {
  return (
    <Box sx={{ p: '40px' }} bgcolor="background.default">
      <ContainerStyled maxWidth="md">
        <Divider
          sx={{
            '::before': {
              border: 'thin double #32a1ce;',
              borderColor: 'text.secondary',
            },
            '::after': {
              border: 'thin solid #32a1ce;',
              borderColor: 'text.secondary',
            },
          }}
        >
          <Typography component="h5" variant="h4">
            Почему «My Care»?
          </Typography>
        </Divider>
        <Grid
          container={true}
          justifyContent="center"
          alignItems="stretch"
          spacing={4}
          sx={{ marginTop: '20px' }}
        >
          <Grid item={true} xs={12} md={4}>
            <Box className={styles.item} sx={{ backgroundColor: 'background.paper' }} boxShadow={1}>
              <Icon className={styles.icon} />
              <Typography variant="body1">Высокая надежность</Typography>
              <Typography color="text.secondary" variant="body2">
                рейтинг ruAAA Эксперт РА
              </Typography>
            </Box>
          </Grid>
          <Grid item={true} xs={12} md={4}>
            <Box className={styles.item} sx={{ backgroundColor: 'background.paper' }} boxShadow={1}>
              <Groups3Icon className={styles.icon} />
              <Typography variant="body1">16 000 000 клиентов</Typography>
              <Typography color="text.secondary" variant="body2">
                доверяют нам
              </Typography>
            </Box>
          </Grid>
          <Grid item={true} xs={12} md={4}>
            <Box className={styles.item} sx={{ backgroundColor: 'background.paper' }} boxShadow={1}>
              <PaidIcon className={styles.icon} />
              <Typography variant="body1">120 млрд рублей</Typography>
              <Typography color="text.secondary" variant="body2">
                страховых выплат за 2023 год
              </Typography>
            </Box>
          </Grid>
        </Grid>
      </ContainerStyled>
    </Box>
  );
};
