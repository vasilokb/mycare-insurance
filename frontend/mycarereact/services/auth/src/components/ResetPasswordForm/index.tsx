import { FC, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import { type SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Snackbar, Typography } from '@mui/material';
import Slide from '@mui/material/Slide';

import { authRoutes } from 'router/routes';
import type { TResetPasswordForm } from 'types/form.types';
import { ResetPasswordSchema } from 'lib/validation';
import { Input, Loader, SubmitButton } from 'ui';
import { useResetPasswordMutation } from '@packages/shared/src/entities/auth';
import { IFullError } from '@packages/shared/src/types';

import s from './ResetPasswordForm.module.scss';

const ResetPasswordForm: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const defaultEmail = params[0].getAll('email')[0];

  const { control, handleSubmit, setError } = useForm<TResetPasswordForm>({
    resolver: zodResolver(ResetPasswordSchema),
    mode: 'onChange',
    defaultValues: { login: defaultEmail ?? '' },
  });

  const [onPasswordReset, { isLoading }] = useResetPasswordMutation();
  const [isSnakbarOpen, setIsSnakbarOpen] = useState(false);

  const onSubmit: SubmitHandler<TResetPasswordForm> = async (data) => {
    try {
      const res = await onPasswordReset(data.login);
      if (res?.error) throw new Error((res?.error as IFullError).data?.message);

      setIsSnakbarOpen(true);
    } catch (error: any) {
      console.error(error);
      setError(`login`, { message: error?.message ?? error });
    }
  };

  const onCloseSnackbar = () => {
    setIsSnakbarOpen(false);
    navigate(authRoutes.login);
  };

  return (
    <>
      <Loader loading={isLoading}>Ищем...</Loader>
      <form onSubmit={handleSubmit(onSubmit)} className={s.form}>
        <Input
          info={
            <>
              <Typography>Укажите адрес электронной почты,</Typography>
              <Typography>который Вы указывали при регистрации</Typography>
            </>
          }
          bg='box'
          control={control}
          name='login'
          max={128}
        />
        <SubmitButton>Войти</SubmitButton>
      </form>
      <Snackbar
        anchorOrigin={{ vertical: 'top', horizontal: 'center' }}
        open={isSnakbarOpen}
        autoHideDuration={2000}
        onClose={onCloseSnackbar}
        slots={{ transition: Slide }}
        message='Письмо с подтверждением отправлено вам на почту'
        key='success_message_reset_pass'
      />
    </>
  );
};

export default ResetPasswordForm;
