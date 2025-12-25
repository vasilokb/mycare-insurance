import { FC, useEffect } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Button, Divider, Grid, Typography } from '@mui/material';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpCredentialsSchema } from 'lib/validation';
import { TSignUpCredentialsForm } from 'types/form.types';
import { nextStep, prevStep } from 'store/authSlice';
import {
  AnimatedContainer,
  CommonCheckboxField,
  CommonTextField,
  PasswordField,
  SubmitButton,
} from 'ui';

import s from './SignupCredentialsForm.module.scss';

export const SignupCredentialsForm: FC = () => {
  const { signUpInfo } = useTypedSelector((s) => s.auth);

  const { control, handleSubmit, trigger, watch, setValue } = useForm<TSignUpCredentialsForm>({
    mode: 'all',
    resolver: zodResolver(SignUpCredentialsSchema),
    defaultValues: signUpInfo?.personal_agreement
      ? signUpInfo
      : {
          personal_agreement: false,
          subscribe_agreement: false,
          agreement: false,
        },
  });
  const dispatch = useTypedDispatch();

  const onFormSubmit: SubmitHandler<TSignUpCredentialsForm> = async (data) => {
    try {
      const isFormValid = await trigger([
        'email',
        'password',
        'personal_agreement',
        'repeatPassword',
      ]);
      if (!isFormValid) return;

      dispatch(nextStep(data));
    } catch (error) {
      console.error(error);
    }
  };

  const onClickGoBack = () => {
    dispatch(prevStep());
  };

  const onAgreeAll = (value: boolean) => {
    setValue('personal_agreement', value);
    setValue('subscribe_agreement', value);
    setValue('agreement', value);
  };

  useEffect(() => {
    const { unsubscribe } = watch(({ personal_agreement, subscribe_agreement, agreement }) => {
      const isAgreeWithAll = personal_agreement && subscribe_agreement;
      if (agreement !== isAgreeWithAll) {
        setValue('agreement', isAgreeWithAll ?? agreement);
      }
    });
    return () => unsubscribe();
  }, [setValue, watch]);

  return (
    <AnimatedContainer>
      <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
        <CommonTextField name="email" control={control} />
        <PasswordField name="password" control={control} />
        <PasswordField info={null} name="repeatPassword" control={control} />
        <CommonCheckboxField
          label="Выбрать все"
          name="agreement"
          value="agreement"
          control={control}
          onChange={onAgreeAll}
          fontSize="medium"
        />
        <Divider />
        <CommonCheckboxField
          label={
            <>
              Я согласен на обработку{' '}
              <Typography fontSize="inherit" component="span" color="primary">
                персональных данных (ПД)
              </Typography>{' '}
              и ознакомился с
              <Typography fontSize="inherit" component="span" color="primary">
                {' '}
                политикой обработки ПД
              </Typography>
            </>
          }
          name="personal_agreement"
          value="personal_agreement"
          control={control}
        />
        <CommonCheckboxField
          label={
            <>
              Я согласен на{' '}
              <Typography fontSize="inherit" component="span" color="primary">
                получение информации о новых продуктах и услугах
              </Typography>
            </>
          }
          name="subscribe_agreement"
          value="subscribe_agreement"
          control={control}
        />
        <Grid container gap={2} justifyContent="space-between" alignItems="center">
          <Grid item xs={5.5}>
            <Button size="large" variant="text" type="button" onClick={onClickGoBack} fullWidth>
              ‹ Назад
            </Button>
          </Grid>
          <Grid item xs={5.5}>
            <SubmitButton full>Далее</SubmitButton>
          </Grid>
        </Grid>
      </form>
    </AnimatedContainer>
  );
};

export default SignupCredentialsForm;
