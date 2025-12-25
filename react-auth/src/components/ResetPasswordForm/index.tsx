import { FC, SyntheticEvent, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import { type SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Typography } from '@mui/material';

import { authRoutes } from 'router/routes';
import type { TResetPasswordForm } from 'types/form.types';
import { ISignUpCredentials } from 'types/auth.types';
import { useSessionStorage } from 'lib/hooks';
import { ResetPasswordSchema } from 'lib/validation';
import { AnimatedContainer, CommonTextField, PasswordField, SubmitButton } from 'ui';
import { useUpdateUserMutation } from 'api/userApiSlice';

import s from './ResetPasswordForm.module.scss';

const ResetPasswordForm: FC = () => {
  const navigate = useNavigate();
  const params = useSearchParams();
  const defaultEmail = params[0].getAll('email')[0];

  const { control, handleSubmit, getFieldState, clearErrors, setError, getValues } =
    useForm<TResetPasswordForm>({
      resolver: zodResolver(ResetPasswordSchema),
      mode: 'onChange',
      defaultValues: { email: defaultEmail ?? '' },
    });

  // const [onGetUserBy] = useGetUserByQuery(); // #TODO взять отсюда loading для кнопки
  const [onUpdateUser] = useUpdateUserMutation();
  const [isEmailConfirmed, setIsEmailConfirmed] = useState(false);
  const [user, setUser] = useState<(ISignUpCredentials & { id: string }) | null>(null);

  const userSessionStorage = useSessionStorage('@mycare/user');

  const onSubmit: SubmitHandler<TResetPasswordForm> = async (data) => {
    try {
      if (data?.password !== data.repeatPassword) {
        setError('repeatPassword', { message: 'Пароли не совпадают' });
        return;
      }

      if (data.password !== user?.password) {
        setError('password', { message: '' });
      }

      const userForUpdate = { ...user, password: data?.password };
      await onUpdateUser(userForUpdate);
      userSessionStorage.set(userForUpdate);

      navigate(authRoutes.login);
    } catch (error) {
      console.error(error);
    }
  };

  const onClickSubmitButton = (e: SyntheticEvent) => {
    const emailState = getFieldState('email');
    const values = getValues();

    const isEmailValid = !emailState.invalid && values.email.length > 0;

    if (isEmailValid && !isEmailConfirmed) {
      e.preventDefault();
      clearErrors('password');

      // const result = await onGetUserBy({ by: 'email', value: values.email }).unwrap();

      // #TODO переделать на норм ответ, когда бэк появится
      setUser({ firstName: 'Test', id: 'ddd', email: values.email, password: values.password });
      setIsEmailConfirmed(true);
    }

    setIsEmailConfirmed(isEmailValid);
  };

  return (
    <form onSubmit={handleSubmit(onSubmit)} className={s.form}>
      <CommonTextField
        info={
          <>
            <Typography>Укажите адрес электронной почты,</Typography>
            <Typography>который Вы указывали при регистрации</Typography>
          </>
        }
        bg="box"
        control={control}
        name="email"
      />
      {isEmailConfirmed && (
        <AnimatedContainer direction="y">
          <PasswordField bg="box" control={control} name="password" />
          <Box sx={{ my: 2 }} />
          <PasswordField bg="box" info={null} control={control} name="repeatPassword" />
        </AnimatedContainer>
      )}
      <SubmitButton onClick={onClickSubmitButton}>Войти</SubmitButton>
    </form>
  );
};

export default ResetPasswordForm;
