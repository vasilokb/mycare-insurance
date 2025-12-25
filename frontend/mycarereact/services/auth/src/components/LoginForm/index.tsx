import { FC, SyntheticEvent, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { type SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Checkbox, FormControlLabel, Grid, Typography } from '@mui/material';

import type { TLogInForm } from 'types/form.types';
import {
  Anchor,
  AnimatedContainer,
  Input,
  Loader,
  PasswordField,
  PhoneNumberField,
  SubmitButton,
} from 'ui';
import { LogInSchema } from 'lib/validation';
import { authRoutes } from 'router/routes';

import { useLogInMutation } from '@packages/shared/src/entities/auth';
import { lsKeys } from '@packages/shared/src/consts';
import { errorsUtils } from '@packages/shared/src/utils';

import s from './LoginForm.module.scss';

const LoginPopover = (
  <>
    <Typography>Укажите номер телефона или</Typography>
    <Typography>адрес электронной почты,</Typography>
    <Typography>которые Вы указывали при регистрации</Typography>
  </>
);


const LoginForm: FC = () => {
  const {
    control,
    handleSubmit,
    getFieldState,
    clearErrors,
    getValues,
    watch,
    setError,
    formState,
  } = useForm<TLogInForm>({
    defaultValues: {
      login: 'test@test.ru',
      password: 'dz!udW!DIPFcrwtn)kh$uT7SOJNiQF',
    },
    resolver: zodResolver(LogInSchema),
    mode: 'onChange',
  });
  const navigate = useNavigate();
  const [isPassVisible, setIsPassVisible] = useState(false);

  const [onLogin, { isLoading }] = useLogInMutation();

  const onSubmit: SubmitHandler<TLogInForm> = async (data) => {
    try {
      const response = await onLogin(data);

      errorsUtils.throwIfExist(response?.error);

      if (response?.data?.user && response?.data?.jwtToken) {
        localStorage.setItem(lsKeys.userId, response?.data?.user?.id);
        localStorage.setItem(lsKeys.jwt, response?.data?.jwtToken);
        navigate('/');
      }
    } catch (error) {
      const { message, status } = errorsUtils.getMsg(error);
      if (status === errorsUtils.statusList[401]) setError('password', { message });
      if (status === errorsUtils.statusList[404]) setError('login', { message });
    }
  };

  const onClickSubmitButton = (e: SyntheticEvent) => {
    const loginState = getFieldState('login');
    const passwordState = getFieldState('password');
    const isLoginValid = !loginState.invalid && loginState.isDirty;

    if (isLoginValid && !isPassVisible) {
      e.preventDefault();
      clearErrors('password');
    }
    setIsPassVisible(isLoginValid || passwordState.isTouched);
  };

  const loginValue = watch('login');

  return (
    <>
      <Loader loading={isLoading}>Ищем...</Loader>
      <form onSubmit={handleSubmit(onSubmit)} className={s.form}>
        {loginValue?.substring?.(0, 1) === '+' ? (
          <PhoneNumberField
            name='login'
            control={control}
            info={LoginPopover}
            rules={{ maxLength: 60 }}
            slotProps={{ input: { autoFocus: true } }} // добавляем автофокус после смены типа логина
            hideOnEmpty // добавляем возможность стереть "+7"
            key='loginpage-login-phone' // добавляем ключ, для меньшего перерендера
          />
        ) : (
          <Input
            slotProps={{ input: { autoFocus: formState?.isDirty } }} // добавляем автофокус если в поле логина уже что-то вводили
            info={LoginPopover}
            control={control}
            name='login'
            max={128}
            key='loginpage-login-email' // добавляем ключ, для меньшего перерендера
          />
        )}

        {isPassVisible && (
          <AnimatedContainer direction='y'>
            <PasswordField control={control} name='password' info={null} />

            <Grid container justifyContent='space-between' alignItems='center'>
              <Grid item>
                <FormControlLabel
                  control={<Checkbox value='remember' name='rememberme' />}
                  label='Запомнить меня'
                />
              </Grid>
              <Grid item>
                <Anchor to={authRoutes.resetPassword + '?email=' + getValues('login')}>
                  Забыли пароль?
                </Anchor>
              </Grid>
            </Grid>
          </AnimatedContainer>
        )}
        <SubmitButton
          disabled={loginValue?.substring(0, 1) === '+' && loginValue.replace('_', '').length < 16}
          onClick={onClickSubmitButton}
        >
          Войти
        </SubmitButton>
      </form>
    </>
  );
};

export default LoginForm;
