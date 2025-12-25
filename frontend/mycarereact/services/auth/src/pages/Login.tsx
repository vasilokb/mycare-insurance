import { FC } from 'react';
import { Button, Divider, Typography } from '@mui/material';

import { authRoutes } from 'router/routes';
import { Anchor } from 'ui';
import { svg } from 'assets/svg';
import { LoginForm, Paper, PageContainer } from 'components';

import { useLocation, useNavigate } from 'react-router-dom';

export const Login: FC = () => {
  const navigate = useNavigate();
  const location = useLocation();

  const handleBack = () => {
    const canGoBack =
      window.history.state?.idx > 0 ||
      location.state?.fromInternal ||
      (document.referrer && new URL(document.referrer).hostname === window.location.hostname);

    canGoBack ? navigate(-1) : navigate('/');
  };

  return (
    <PageContainer>
      <Paper fixedWidth>
        <Typography variant='h5' component='h1'>
          Вход в личный кабинет
        </Typography>
        <Button
          onClick={handleBack}
          sx={{
            position: 'absolute',
            right: '10px',
            top: '10px',
            fontSize: '24px',
            minWidth: '32px',
            height: '32px',
            borderRadius: '100%',
            color: 'text.primary',
          }}
        >
          &times;
        </Button>
        <LoginForm />
        <Divider sx={{ color: 'divider', fontSize: 12, mb: 1 }}>Войти через</Divider>
        <Button
          variant='outlined'
          size='large'
          sx={{ backgroundColor: 'background.paper' }}
          startIcon={<svg.GoogleSvg />}
        >
          <Typography sx={{ color: 'text.primary', fontWeight: 700 }}>
            Войти через Google
          </Typography>
        </Button>
        <Typography align='center'>
          Нет аккаунта? <Anchor to={authRoutes.auth}>Зарегистрироваться</Anchor>
        </Typography>
      </Paper>
    </PageContainer>
  );
};
