import { zodResolver } from '@hookform/resolvers/zod';
import { FormProvider, useForm } from 'react-hook-form';
import { Box } from '@mui/material';
import { useState, type SyntheticEvent } from 'react';
import { LegalPersonalSchema } from 'validation/legal/formSchemas';
import type { LegalPersonalFormEntity } from 'validation/types/schemas';
import { CommonDatePicker, CommonTextField } from '../../../UI';
import { FormWrapper } from '../components/FormWrapper';
import { FormFooter } from '../components/FormFooter';
import { FormHeader } from '../components/FormHeader';
import s from '../styles/form.module.css';

interface Props {
  data?: LegalPersonalFormEntity;
  onClose: (e: SyntheticEvent) => void;
}
export const LegalPersonalForm = ({ data, onClose }: Props) => {
  const methods = useForm<LegalPersonalFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(LegalPersonalSchema),
  });
  const { handleSubmit, control } = methods;
  const [disabled, setDisabled] = useState(!!data);

  const onSubmit = (data: LegalPersonalFormEntity) => {
    fetch('https://jsonplaceholder.typicode.com/posts', {
      method: 'POST',
      headers: {
        'Content-type': 'application/json',
      },
      body: JSON.stringify(data),
    });
  };

  return (
    <FormWrapper>
      <FormHeader>Личные данные</FormHeader>
      <FormProvider {...methods}>
        <Box
          component="form"
          aria-label="legal-personal-form"
          onSubmit={handleSubmit(onSubmit)}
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
            <CommonTextField control={control} name="role" disabled={disabled} />
          </Box>
          <FormFooter
            onCancel={data ? () => setDisabled(true) : onClose}
            isFilled={disabled}
            enableForm={() => setDisabled(false)}
          />
        </Box>
      </FormProvider>
    </FormWrapper>
  );
};

export default LegalPersonalForm;
