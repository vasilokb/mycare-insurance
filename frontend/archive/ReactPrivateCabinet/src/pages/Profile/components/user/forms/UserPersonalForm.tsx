import { useState, type MouseEventHandler, useMemo, useEffect } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { CommonDatePicker, CommonTextField } from '../../UI';
import { FormProvider, useForm } from 'react-hook-form';
import { UserPersonalSchema } from 'validation/legal/formSchemas';
import type { UserPersonalFormEntity } from 'validation/types/schemas';
import { FormWrapper } from '../../legal/forms/components/FormWrapper';
import { FormFooter } from '../../legal/forms/components/FormFooter';
import { FormHeader } from '../../legal/forms/components/FormHeader';
import s from '../../legal/forms/styles/form.module.css';

interface Props {
  data?: UserPersonalFormEntity;
  onClose: (e: MouseEventHandler) => void;
}

export const UserPersonalForm = ({ data, onClose }: Props) => {
  const methods = useForm<UserPersonalFormEntity>({
    mode: 'all',
    defaultValues: useMemo(() => {
      return data;
    }, [data]),
    resolver: zodResolver(UserPersonalSchema),
  });
  const { handleSubmit, control, getValues, reset } = methods;

  const [disabled, setDisabled] = useState(!!data);

  const [lastName, setLastName] = useState(data?.lastName);
  const [firstName, setFirstName] = useState(data?.firstName);
  const [middleName, setMiddleName] = useState(data?.middleName);
  const [birthDate, setBirthDate] = useState(data?.birthDate);

  useEffect(() => {}, [lastName, firstName, middleName, birthDate]);

  const submitForm = (data: Props['data']) => {
    fetch('https://jsonplaceholder.typicode.com/posts', {
      method: 'POST',
      headers: {
        'Content-type': 'application/json',
      },
      body: JSON.stringify(data),
    });
  };

  const handleSave = () => {
    setLastName(getValues('lastName'));
    setFirstName(getValues('firstName'));
    setMiddleName(getValues('middleName'));
    setBirthDate(getValues('birthDate'));

    setDisabled(true);
  };

  const handleClose = (event) => {
    if (lastName || middleName || firstName || birthDate) {
      setDisabled(true);
      reset({
        firstName: firstName || '',
        middleName: middleName || '',
        lastName: lastName || '',
        birthDate: birthDate || '',
      });
    } else {
      onClose(event);
    }
  };
  const handleFalseDisabled = () => {
    setDisabled(false);
  };

  return (
    <FormWrapper>
      <FormHeader>Личные данные</FormHeader>
      <FormProvider {...methods}>
        <Box
          component="form"
          onSubmit={handleSubmit(submitForm)}
          sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}
        >
          <CommonTextField control={control} name="lastName" disabled={disabled} />
          <CommonTextField control={control} name="firstName" disabled={disabled} />
          <CommonTextField
            control={control}
            name="middleName"
            disabled={disabled}
            rules={{ required: false }}
          />

          <Box className={s.half}>
            <CommonDatePicker control={control} name="birthDate" disabled={disabled} />
          </Box>
          <FormFooter
            onCancel={handleClose}
            isFilled={disabled}
            enableForm={handleFalseDisabled}
            onSave={handleSave}
          />
        </Box>
      </FormProvider>
    </FormWrapper>
  );
};

export default UserPersonalForm;
