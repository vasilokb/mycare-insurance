import { FC, useEffect } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Button, Divider, Grid, Typography } from '@mui/material';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpCredentialsSchema } from 'lib/validation';
import { TSignUpCredentialsForm } from 'types/form.types';
import { AnimatedContainer, Checkbox, Input, PasswordField, SubmitButton } from 'ui';

import s from './SignupCredentialsForm.module.scss';
import { nextStep, prevStep } from '@packages/shared/src/entities/auth';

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

  const [agreement, subscribe_agreement, personal_agreement] = watch([
    'agreement',
    'subscribe_agreement',
    'personal_agreement',
  ]);

  useEffect(() => {
    const isAgreeWithAll = personal_agreement && subscribe_agreement;
    if (agreement !== isAgreeWithAll) {
      setValue('agreement', isAgreeWithAll ?? agreement);
    }
  }, [setValue, agreement, subscribe_agreement, personal_agreement]);

  return (
    <AnimatedContainer>
      <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
        <Input name="email" control={control} />
        <PasswordField name="password" control={control} />
        <PasswordField info={null} name="repeatPassword" control={control} />
        <Checkbox
          label="Выбрать все"
          name="agreement"
          control={control}
          value={agreement}
          onChange={onAgreeAll}
          fontSize="medium"
        />
        <Divider />
        <Checkbox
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
          value={personal_agreement}
          control={control}
        />
        <Checkbox
          label={
            <>
              Я согласен на{' '}
              <Typography fontSize="inherit" component="span" color="primary">
                получение информации о новых продуктах и услугах
              </Typography>
            </>
          }
          name="subscribe_agreement"
          value={subscribe_agreement}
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
