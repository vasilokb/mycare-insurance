import { FC } from 'react';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Button, Grid, Typography } from '@mui/material';

import { useTypedSelector, useTypedDispatch } from 'lib/hooks';
import { SignUpUserInfoSchema } from 'lib/validation';
import { TSignUpUserInfoForm } from 'types/form.types';
import { AnimatedContainer, Input, PhoneNumberField, DatePicker, SubmitButton } from 'ui';
import GenderToggle from 'components/GenderToggle';

import s from './SignupUserform.module.scss';
import { nextStep, prevStep } from '@packages/shared/src/entities/auth';

const SignupUserForm: FC = () => {
  const { signUpInfo, authType } = useTypedSelector((s) => s.auth);

  const { control, getValues, trigger, handleSubmit } = useForm<TSignUpUserInfoForm>({
    mode: 'all',
    resolver: zodResolver(SignUpUserInfoSchema),
    defaultValues: signUpInfo?.dateOfBirth
      ? { ...signUpInfo, dateOfBirth: new Date(signUpInfo.dateOfBirth) }
      : undefined,
  });
  const dispatch = useTypedDispatch();

  const onClickBack = () => {
    dispatch(prevStep());
  };

  const onFormSubmit = async () => {
    try {
      const isFormValid = await trigger([
        'firstName',
        'lastName',
        'dateOfBirth',
        'phoneNumber',
        'gender',
      ]);
      if (!isFormValid) return;

      const data = getValues();
      dispatch(nextStep(data));
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <AnimatedContainer>
      <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
        {authType === 'legal' && (
          <Typography color='text.disabled'>
            Именно с этим человеком мы будем связываться по договорам корпоративного страхования
          </Typography>
        )}
        <Input max={40} name='lastName' control={control} />
        <Input max={40} name='firstName' control={control} />
        <Input name='middleName' rules={{ required: false, maxLength: 40 }} control={control} />
        <PhoneNumberField
          info={
            <>
              <Typography>Укажите номер телефона, на</Typography>
              <Typography>который будет отправлено СМС</Typography>
              <Typography>для подтверждение регистрации</Typography>
            </>
          }
          name='phoneNumber'
          control={control}
        />
        <GenderToggle name='gender' control={control} />
        <DatePicker controller={{ name: 'dateOfBirth', control }} />
      </form>
      <Box sx={{ my: 1 }} />
      <Grid container gap={2} justifyContent='space-between' alignItems='center'>
        <Grid item xs={5.5}>
          <Button size='large' variant='text' type='button' onClick={onClickBack} fullWidth>
            ‹ Назад
          </Button>
        </Grid>
        <Grid item xs={5.5}>
          <SubmitButton full onClick={onFormSubmit}>
            Далее
          </SubmitButton>
        </Grid>
      </Grid>
    </AnimatedContainer>
  );
};

export default SignupUserForm;
