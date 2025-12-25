import { FC } from 'react';
import { Typography } from '@mui/material';

import { PageContainer, Paper, ResetPasswordForm } from 'components';

const ResetPassword: FC = () => {
  return (
    <PageContainer bg='default'>
      <Paper fixedWidth>
        <Typography variant='h5' component='h1'>
          Восстановление пароля
        </Typography>
        <Typography>
          Введите ваш e-mail, используемый для входа. Мы вышлем письмо для сброса пароля.
        </Typography>
        <ResetPasswordForm />
      </Paper>
    </PageContainer>
  );
};

export default ResetPassword;
