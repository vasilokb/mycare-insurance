import { FC, useCallback, useEffect, useMemo, useState } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Grid, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpConfirmationSchema } from 'lib/validation';
import { events } from 'lib/utils';
import { TSignUpConfirmatinoForm } from 'types/form.types';
import { IAuthEventDto } from 'types/event.types';
import { AnimatedContainer, Input, Loader, Skeleton, SubmitButton, TimerButton } from 'ui';

import {
  resetAll,
  resetSignUpInfo,
  setIsAuth,
  useSignUpLegalMutation,
  useSignUpMutation,
} from '@packages/shared/src/entities/auth';
import { TUserGender } from '@packages/shared/src/entities/user';
import { dateUtils } from '@packages/shared/src/utils';
import { lsKeys } from '@packages/shared/src/consts';
import { IError } from '@packages/shared/src/types';

import s from './SignupConfirmationForm.module.scss';

const confirmationCodeFromEmail = '';

export const SignupConfirmationForm: FC = () => {
  const [isEmailConfirmed] = useState<boolean>(false);
  const { signUpInfo, authType } = useTypedSelector((s) => s.auth);
  const [error, setError] = useState<string>('');
  const navigate = useNavigate();

  const [signUpAsIndividual, signUpAsIndividualInfo] = useSignUpMutation();
  const [signUpAsCompany, signUpAsCompanyInfo] = useSignUpLegalMutation();

  const isLoading = signUpAsIndividualInfo.isLoading || signUpAsCompanyInfo.isLoading;

  const { control, handleSubmit } = useForm<TSignUpConfirmatinoForm>({
    mode: 'onChange',
    resolver: zodResolver(SignUpConfirmationSchema),
  });
  const dispatch = useTypedDispatch();

  const hiddenPhone = useMemo(
    () => signUpInfo?.phoneNumber?.replace(/\+7\(\d{3}\)\d{3}/, '+7 (***) ***'),
    [signUpInfo?.phoneNumber]
  );

  const handleGoMainPage = () => {
    dispatch(resetAll());
    navigate('/');
  };

  const onFormSubmit: SubmitHandler<TSignUpConfirmatinoForm> = async (data) => {
    try {
      const result = await onCheckCode(data.phoneCode, 'phone');
      if (result) {
        dispatch(setIsAuth(true));
        handleGoMainPage();
      }
    } catch (error) {
      console.error(error);
    }
  };

  const onClickOpenEmail = () => {
    window.open('https://mail.google.com/mail/u/0/#inbox', '_blank');
  };

  const onCheckCode = useCallback(async (code: string, by: 'email' | 'phone' = 'email') => {
    const result = await !!by; // всегда true, просто пока бэка нет

    if (!result) setError('Неверный код');
    return result;
  }, []);

  const onSendSmsCode = async () => {
    try {
      await 1;
    } catch (error) {
      console.error(error);
    }
  };

  const onSignUp = async () => {
    try {
      const userCreateDto = {
        birthDate: dateUtils.getDateToBackend(signUpInfo.dateOfBirth),
        firstName: signUpInfo.firstName,
        gender: signUpInfo.gender as TUserGender,
        lastName: signUpInfo.lastName,
        phone: signUpInfo.phoneNumber,
        email: signUpInfo.email,
        middleName: signUpInfo.middleName,
        password: signUpInfo.password,
      };

      let response;

      if (authType === 'user') {
        response = await signUpAsIndividual(userCreateDto);
      } else {
        response = await signUpAsCompany({
          ...userCreateDto,
          companyName: signUpInfo.companyName,
          inn: signUpInfo.inn,
        });
      }

      if (response?.error) throw new Error((response?.error as { data: IError })?.data?.message);

      if (response?.data) {
        localStorage.setItem(lsKeys.jwt, response?.data?.jwtToken);
        localStorage.setItem(lsKeys.userId, response?.data?.user?.id);
        document.dispatchEvent(
          new CustomEvent<IAuthEventDto>(events.auth, { detail: { isLogin: true } })
        );
        response?.data?.jwtToken && dispatch(resetSignUpInfo());
      }
    } catch (err) {
      setError(err?.message);
      console.log(err);
    }
  };

  useEffect(() => {
    if (!confirmationCodeFromEmail && !!signUpInfo?.email) {
      onSignUp();
    }
  }, [confirmationCodeFromEmail, signUpInfo]);

  if (error.length) {
    return (
      <AnimatedContainer>
        <Box className={s.form}>
          <Typography variant='h6'>Произошла ошибка</Typography>
          <Typography color='error'>{error}</Typography>
          <SubmitButton full onClick={handleGoMainPage}>
            На главную
          </SubmitButton>
        </Box>
      </AnimatedContainer>
    );
  }

  return (
    <>
      <Loader loading={isLoading} />
      <AnimatedContainer>
        {!isEmailConfirmed ? (
          <Box className={s.form}>
            <Skeleton loading={isLoading}>
              <Typography variant='h6'>Подтверждение адреса электронной почты</Typography>
            </Skeleton>
            <Skeleton height={20} loading={isLoading}>
              <Typography>
                На ваш адрес электронной почты выслано письмо с инструкцией для подтверждения
              </Typography>
            </Skeleton>
            <Skeleton height={50} loading={isLoading}>
              <Typography color='error'>{error}</Typography>
              <SubmitButton full onClick={onClickOpenEmail}>
                Проверить почту
              </SubmitButton>
            </Skeleton>
            <Skeleton height={40} loading={isLoading}>
              <SubmitButton full onClick={handleGoMainPage}>
                На главную
              </SubmitButton>
            </Skeleton>
          </Box>
        ) : (
          <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
            <Typography color='text.secondary' textAlign='left'>
              На ваш мобильный телефон {hiddenPhone} отправлен код подтверждения, введите его ниже,
              чтобы закончить регистрацию.
            </Typography>
            <Grid container>
              <Grid item xs={9}>
                <Input name='phoneCode' max={4} control={control} />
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
    </>
  );
};

export default SignupConfirmationForm;
