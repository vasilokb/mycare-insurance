import { FC, useEffect } from 'react';
import { SubmitHandler, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Button, Divider } from '@mui/material';

import { useTypedDispatch, useTypedSelector } from 'lib/hooks';
import { SignUpCheckCredentialsSchema } from 'lib/validation';
import { TSignUpCheckCredentialsForm } from 'types/form.types';
import { AnimatedContainer, Checkbox, Input, PasswordField, SubmitButton } from 'ui';

import s from './SignupCredentialsForm.module.scss';
import { nextStep, prevStep } from '@packages/shared/src/entities/auth';
import { PdfLink } from '../PDFLink/PDFLink';

export const SignupCredentialsForm: FC = () => {
  const { signUpInfo, authType } = useTypedSelector((s) => s.auth);

  const { control, handleSubmit, trigger, watch, setValue } = useForm<TSignUpCheckCredentialsForm>({
    mode: 'all',
    resolver: zodResolver(SignUpCheckCredentialsSchema),
    defaultValues: signUpInfo?.personal_agreement
      ? signUpInfo
      : {
          personal_agreement: false,
          subscribe_agreement: false,
          agreement: false,
        },
  });
  const dispatch = useTypedDispatch();

  const onFormSubmit: SubmitHandler<TSignUpCheckCredentialsForm> = async (data) => {
    try {
      const isFormValid = await trigger([
        'email',
        'password',
        'repeatPassword',
        'personal_agreement',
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

  const agreementText = agreement ? 'Отменить все' : 'Выбрать все';

  useEffect(() => {
    const isAgreeWithAll = personal_agreement && subscribe_agreement;
    if (agreement !== isAgreeWithAll) {
      setValue('agreement', isAgreeWithAll ?? agreement);
    }
  }, [setValue, agreement, subscribe_agreement, personal_agreement]);

  return (
    <AnimatedContainer>
      <form className={s.form} onSubmit={handleSubmit(onFormSubmit)}>
        <Input name='email' max={128} control={control} />
        <PasswordField rules={{ maxLength: 50 }} name='password' control={control} />
        <PasswordField
          info={null}
          rules={{ maxLength: 50 }}
          name='repeatPassword'
          control={control}
        />
        <Checkbox
          label={agreementText}
          name='agreement'
          control={control}
          onChange={onAgreeAll}
          fontSize='medium'
        />
        <Divider />
        <Checkbox
          label={
            <>
              Я согласен на обработку{' '}
              <PdfLink pdfName='personalDataPolicy'>персональных данных (ПД)</PdfLink>
              ознакомился с
              <PdfLink pdfName='personalDataProcessingPolicy'> политикой обработки ПД</PdfLink>
            </>
          }
          name='personal_agreement'
          control={control}
        />
        <Checkbox
          label={
            <>
              Я согласен на{' '}
              <PdfLink pdfName='subscribeAgreement'>
                получение информации о новых продуктах и услугах
              </PdfLink>
            </>
          }
          name='subscribe_agreement'
          control={control}
        />
        <div className={s.nav}>
          {authType === 'legal' && (
            <Button size='large' variant='text' type='button' onClick={onClickGoBack} fullWidth>
              ‹ Назад
            </Button>
          )}
          <SubmitButton full>Далее</SubmitButton>
        </div>
      </form>
    </AnimatedContainer>
  );
};

export default SignupCredentialsForm;
