import { FC } from 'react';
import { Typography } from '@mui/material';

import { Card, PageContainer, ResetPasswordForm } from 'components';

const ResetPassword: FC = () => {
  return (
    <PageContainer bg="default">
      <Card fixedWidth>
        <Typography variant="h5" component="h1">
          Восстановление пароля
        </Typography>
        <Typography>
          Введите ваш e-mail, используемый для входа. Мы вышлем письмо для сброса пароля.
        </Typography>
        <ResetPasswordForm />
      </Card>
    </PageContainer>
  );
};

export default ResetPassword;
