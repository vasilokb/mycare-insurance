import { FC } from 'react';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Button, Typography } from '@mui/material';

import { useTypedSelector, useTypedDispatch } from 'lib/hooks';
import { SignUpUserInfoSchema } from 'lib/validation';
import { TSignUpUserInfoForm } from 'types/form.types';
import { nextStep, prevStep } from 'store/authSlice';
import {
  AnimatedContainer,
  CommonTextField,
  PhoneNumberField,
  CommonDatePicker,
  SubmitButton,
} from 'ui';
import GenderToggle from 'components/GenderToggle';

import s from './SignupUserform.module.scss';

const SignupUserForm: FC = () => {
  const { signUpInfo, authType } = useTypedSelector((s) => s.auth);

  const { control, getValues, trigger } = useForm<TSignUpUserInfoForm>({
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
      <form className={s.form}>
        {authType === 'legal' && (
          <Typography color="text.disabled">
            Именно с этим человеком мы будем связываться по договорам корпоративного страхования
          </Typography>
        )}
        <CommonTextField name="lastName" control={control} />
        <CommonTextField name="firstName" control={control} />
        <CommonTextField name="middleName" rules={{ required: false }} control={control} />
        <PhoneNumberField
          info={
            <>
              <Typography>Укажите номер телефона, на</Typography>
              <Typography>который будет отправлено СМС</Typography>
              <Typography>для подтверждение регистрации</Typography>
            </>
          }
          name="phoneNumber"
          control={control}
        />
        <GenderToggle name="gender" control={control} />
        <CommonDatePicker name="dateOfBirth" control={control} />
      </form>
      <Box sx={{ my: 1 }} />
      <div className={s.nav}>
        {authType === 'legal' && (
          <Button size="large" variant="text" type="button" onClick={onClickBack} fullWidth>
            ‹ Назад
          </Button>
        )}
        <SubmitButton full onClick={onFormSubmit}>
          Далее
        </SubmitButton>
      </div>
    </AnimatedContainer>
  );
};

export default SignupUserForm;
