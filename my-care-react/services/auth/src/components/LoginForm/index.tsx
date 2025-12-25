import { FC, SyntheticEvent, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { type SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Checkbox, FormControlLabel, Grid, Typography } from '@mui/material';

import type { TLogInForm } from 'types/form.types';
import { Anchor, AnimatedContainer, Input, PasswordField, SubmitButton } from 'ui';
import { useSessionStorage } from 'lib/hooks';
import { LogInSchema } from 'lib/validation';
import { authRoutes } from 'router/routes';
import { events } from 'lib/utils';
import { IAuthEventDto } from 'types/event.types';

import { useLogInMutation } from '@packages/shared/src/entities/auth';

import s from './LoginForm.module.scss';

const LoginForm: FC = () => {
  const { control, handleSubmit, getFieldState, clearErrors, getValues } = useForm<TLogInForm>({
    resolver: zodResolver(LogInSchema),
    mode: 'onChange',
  });
  const navigate = useNavigate();
  const [onLogin, loginState] = useLogInMutation();
  const [isPassVisible, setIsPassVisible] = useState(false);

  const userSessionStorage = useSessionStorage('@mycare/user');

  const onSubmit: SubmitHandler<TLogInForm> = async (data) => {
    try {
      const response = await onLogin(data).unwrap();

      if (loginState?.error) {
        throw new Error(loginState.error as string);
      }

      if (response?.user && response?.tokens) {
        userSessionStorage.set(response?.user);
        localStorage.setItem('@mycare/access_token', response?.tokens?.access_token);
        document.dispatchEvent(
          new CustomEvent<IAuthEventDto>(events.auth, { detail: { isLogin: true } })
        );
        navigate('/');
      }
    } catch (error) {
      console.error(error);
    }
  };

  const onClickSubmitButton = (e: SyntheticEvent) => {
    const emailState = getFieldState('email');
    const isEmailValid = !emailState.invalid && emailState.isDirty;

    if (isEmailValid && !isPassVisible) {
      e.preventDefault();
      clearErrors('password');
    }
    setIsPassVisible(isEmailValid);
  };

  return (
    <form onSubmit={handleSubmit(onSubmit)} className={s.form}>
      <Input
        info={
          <>
            <Typography>Укажите номер телефона или</Typography>
            <Typography>адрес электронной почты,</Typography>
            <Typography>которые Вы указывали при регистрации</Typography>
          </>
        }
        control={control}
        name="email"
      />
      {isPassVisible && (
        <AnimatedContainer direction="y">
          <PasswordField control={control} name="password" />

          <Grid container justifyContent="space-between" alignItems="center">
            <Grid item>
              <FormControlLabel
                control={<Checkbox value="remember" name="rememberme" />}
                label="Запомнить меня"
              />
            </Grid>
            <Grid item>
              <Anchor to={authRoutes.resetPassword + '?email=' + getValues('email')}>
                Забыли пароль?
              </Anchor>
            </Grid>
          </Grid>
        </AnimatedContainer>
      )}
      <SubmitButton onClick={onClickSubmitButton}>Войти</SubmitButton>
    </form>
  );
};

export default LoginForm;
