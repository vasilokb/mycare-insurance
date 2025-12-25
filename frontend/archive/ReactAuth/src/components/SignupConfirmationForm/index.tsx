import { FC, useCallback, useEffect, useMemo, useState } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Grid, Typography } from '@mui/material';
import { useNavigate, useSearchParams } from 'react-router-dom';

import { useSessionStorage, useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpConfirmationSchema } from 'lib/validation';
import { TSignUpConfirmatinoForm } from 'types/form.types';
import { resetAll, setIsAuth } from 'store/authSlice';
import { AnimatedContainer, CommonTextField, SubmitButton, TimerButton } from 'ui';

import s from './SignupConfirmationForm.module.scss';
import { IAuthEventDto } from 'types/event.types';
import { events } from 'lib/utils';

export const SignupConfirmationForm: FC = () => {
  const params = useSearchParams();
  const userSessionStorage = useSessionStorage('@mycare/user');
  const confirmationCodeFromEmail = params?.[0]?.getAll('code')?.[0];

  const [isEmailConfirmed, setIsEmailConfirmed] = useState<boolean>(false);
  const { signUpInfo } = useTypedSelector((s) => s.auth);
  const [error, setError] = useState<string>('');
  const navigate = useNavigate();

  const { control, handleSubmit } = useForm<TSignUpConfirmatinoForm>({
    mode: 'onChange',
    resolver: zodResolver(SignUpConfirmationSchema),
  });
  const dispatch = useTypedDispatch();

  const hiddenPhone = useMemo(
    () => signUpInfo?.phoneNumber?.replace(/\+7\(\d{3}\)\d{3}/, '+7 (***) ***'),
    [signUpInfo?.phoneNumber]
  );

  const onFormSubmit: SubmitHandler<TSignUpConfirmatinoForm> = async (data) => {
    try {
      const result = await onCheckCode(data.phoneCode, 'phone');

      if (result) {
        dispatch(setIsAuth(true));
        userSessionStorage.set(signUpInfo);
        document.dispatchEvent(
          new CustomEvent<IAuthEventDto>(events.auth, { detail: { isLogin: true } })
        );
        dispatch(resetAll());
        navigate('/');
      }
    } catch (error) {
      console.error(error);
    }
  };

  const onClickOpenEmail = () => {
    window.open('https://mail.google.com/mail/u/0/#inbox', '_blank');
  };

  const onCheckCode = useCallback(async (code: string, by: 'email' | 'phone' = 'email') => {
    // const result = fetch(`url/?type=${by}`)
    const result = await !!by; // всегда true, просто пока бэка нет

    if (!result) {
      setError('Неверный код');
    }
    return result;
  }, []);

  const onSendSmsCode = async () => {
    try {
      // отправлять на сервер запрос за новым кодом
      await 1;
    } catch (error) {
      console.error(error);
    }
  };

  useEffect(() => {
    !!confirmationCodeFromEmail && onCheckCode(confirmationCodeFromEmail).then(setIsEmailConfirmed);
  }, [confirmationCodeFromEmail, onCheckCode]);

  useEffect(() => {
    isEmailConfirmed && onSendSmsCode();
  }, [isEmailConfirmed]);

  return (
    <AnimatedContainer>
      {!isEmailConfirmed ? (
        <Box className={s.form}>
          <Typography variant="h6">Подтверждение адреса электронной почты</Typography>
          <Typography>
            На ваш адрес электронной почты выслано письмо с инструкцией для подтверждения
          </Typography>
          {error && <Typography>{error}</Typography>}
          <SubmitButton full onClick={onClickOpenEmail}>
            Проверить почту
          </SubmitButton>
        </Box>
      ) : (
        <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
          <Typography color="text.secondary" textAlign="left">
            На ваш мобильный телефон {hiddenPhone} отправлен код подтверждения, введите его ниже,
            чтобы закончить регистрацию.
          </Typography>
          <Grid container>
            <Grid item xs={9}>
              <CommonTextField name="phoneCode" control={control} />
            </Grid>
            <Grid item xs={3}>
              <TimerButton onClick={onSendSmsCode}>Выслать код еще раз</TimerButton>
            </Grid>
          </Grid>
          <SubmitButton full onClick={() => onFormSubmit({})}>
            Продолжить
          </SubmitButton>
        </form>
      )}
    </AnimatedContainer>
  );
};

export default SignupConfirmationForm;
