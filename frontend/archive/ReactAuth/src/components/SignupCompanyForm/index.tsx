import { FC } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpLegalSchema } from 'lib/validation';
import { TSignUpLegalForm } from 'types/form.types';
import { nextStep } from 'store/authSlice';
import { AnimatedContainer, CommonTextField, SubmitButton } from 'ui';

import s from './SignupCompanyForm.module.scss';
import { Typography } from '@mui/material';

export const SignupCompanyForm: FC = () => {
  const { signUpInfo } = useTypedSelector((s) => s.auth);

  const { control, handleSubmit, trigger } = useForm<TSignUpLegalForm>({
    mode: 'onChange',
    resolver: zodResolver(SignUpLegalSchema),
    defaultValues: signUpInfo?.inn ? signUpInfo : undefined,
  });
  const dispatch = useTypedDispatch();

  const onFormSubmit: SubmitHandler<TSignUpLegalForm> = async (data) => {
    try {
      const isFormValid = await trigger(['companyName', 'inn']);
      if (!isFormValid) return;

      dispatch(nextStep(data));
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <AnimatedContainer>
      <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
        <CommonTextField name="companyName" control={control} />
        <CommonTextField
          name="inn"
          control={control}
          info={
            <>
              <Typography>Для группы компаний укажите ИНН компании,</Typography>
              <Typography>с которой заключен договор страхования</Typography>
            </>
          }
        />
        <SubmitButton full>Далее</SubmitButton>
      </form>
    </AnimatedContainer>
  );
};

export default SignupCompanyForm;
