import { Box } from '@mui/material';
import { CommonDatePicker, CommonTextField } from '../../../UI';
import { zodResolver } from '@hookform/resolvers/zod';
import { useState, type SyntheticEvent } from 'react';
import { useForm } from 'react-hook-form';
import type { BasisFormEntity } from 'validation/types/schemas';
import { BasisSchema } from 'validation/legal/formSchemas';
import { FormWrapper } from '../components/FormWrapper';
import { FormFooter } from '../components/FormFooter';
import { FormHeader } from '../components/FormHeader';
import s from '../styles/form.module.css';

interface Props {
  data?: BasisFormEntity;
  onClose: (e: SyntheticEvent) => void;
}
export const BasisForm = ({ data, onClose }: Props) => {
  const { handleSubmit, control } = useForm<BasisFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(BasisSchema),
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
      <FormHeader>Документ - основание</FormHeader>
      <Box
        component="form"
        onSubmit={handleSubmit(submitForm)}
        sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}
      >
        <CommonTextField control={control} name="basisType" disabled={disabled} />
        <CommonTextField control={control} name="basisNumber" disabled={disabled} />

        <Box className={s.half}>
          <CommonDatePicker control={control} name="basisStartDate" disabled={disabled} />
          <CommonDatePicker control={control} name="basisEndDate" disabled={disabled} />
        </Box>
        <FormFooter
          onCancel={data ? () => setDisabled(true) : onClose}
          isFilled={disabled}
          enableForm={() => setDisabled(false)}
        />
      </Box>
    </FormWrapper>
  );
};

export default BasisForm;
