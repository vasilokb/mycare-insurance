import { FC } from 'react';
import { Button, Divider, Typography } from '@mui/material';

import { authRoutes } from 'router/routes';
import { Anchor } from 'ui';
import { svg } from 'assets/svg';
import { LoginForm, Card, PageContainer } from 'components';

export const Login: FC = () => {
  return (
    <PageContainer>
      <Card asBox fixedWidth>
        <Typography variant="h5" component="h1">
          Вход в личный кабинет
        </Typography>
        <LoginForm />
        <Divider sx={{ color: 'divider', fontSize: 12, mb: 1 }}>Войти через</Divider>
        <Button
          variant="outlined"
          size="large"
          sx={{ backgroundColor: 'background.default' }}
          startIcon={<svg.GoogleSvg />}
        >
          <Typography sx={{ color: 'text.primary' }}>Войти через Google</Typography>
        </Button>
        <Typography align="center">
          Нет аккаунта? <Anchor to={authRoutes.auth}>Зарегистрироваться</Anchor>
        </Typography>
      </Card>
    </PageContainer>
  );
};
