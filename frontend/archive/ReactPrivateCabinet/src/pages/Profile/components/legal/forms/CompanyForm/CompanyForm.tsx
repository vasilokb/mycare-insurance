import { Box } from '@mui/material';
import { CommonTextField } from '../../../UI';
import { zodResolver } from '@hookform/resolvers/zod';
import { CompanySchema } from 'validation/legal/formSchemas';
import type { CompanyFormEntity } from 'validation/types/schemas';
import { useState, type SyntheticEvent } from 'react';
import { useForm } from 'react-hook-form';
import { FormFooter } from '../components/FormFooter';
import { FormWrapper } from '../components/FormWrapper';
import { FormHeader } from '../components/FormHeader';
import s from '../styles/form.module.css';

interface Props {
  data?: CompanyFormEntity;
  onClose: (e: SyntheticEvent) => void;
}
export const CompanyForm = ({ data, onClose }: Props) => {
  const { handleSubmit, control } = useForm<CompanyFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(CompanySchema),
  });

  const [disabled, setDisabled] = useState(!!data);
  const submitForm = (data: Props['data']) => {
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
      <FormHeader>Данные компании</FormHeader>
      <Box
        component="form"
        onSubmit={handleSubmit(submitForm)}
        sx={{ display: 'flex', flexDirection: 'column', gap: '10px' }}
      >
        <CommonTextField control={control} name="fullName" disabled={disabled} />
        <CommonTextField
          control={control}
          name="shortName"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField control={control} name="INN" disabled={disabled} />
        <CommonTextField control={control} name="OGRN" disabled={disabled} />
        <CommonTextField control={control} name="KPP" disabled={disabled} />
        <CommonTextField
          control={control}
          name="bank"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField
          control={control}
          name="accountNumber"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField
          control={control}
          name="country"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField
          control={control}
          name="region"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField
          control={control}
          name="district"
          disabled={disabled}
          rules={{ required: false }}
        />
        <CommonTextField
          control={control}
          name="city"
          disabled={disabled}
          rules={{ required: false }}
        />

        <Box className={s.half}>
          <CommonTextField
            control={control}
            name="street"
            disabled={disabled}
            rules={{ required: false }}
          />
          <CommonTextField
            control={control}
            name="house"
            disabled={disabled}
            rules={{ required: false }}
          />
        </Box>
        <Box className={s.half}>
          <CommonTextField
            control={control}
            name="entrance"
            disabled={disabled}
            rules={{ required: false }}
          />
          <CommonTextField
            control={control}
            name="office"
            disabled={disabled}
            rules={{ required: false }}
          />
        </Box>
        <FormFooter
          onCancel={data ? () => setDisabled(true) : onClose}
          enableForm={() => setDisabled(false)}
          isFilled={!!data}
        />
      </Box>
    </FormWrapper>
  );
};

export default CompanyForm;
