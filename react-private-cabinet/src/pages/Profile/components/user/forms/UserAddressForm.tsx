import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { useState, MouseEventHandler, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import type { UserAddressFormEntity } from 'validation/types/schemas';
import { CommonTextField } from '../../UI';
import { FormWrapper } from '../../legal/forms/components/FormWrapper';
import { FormFooter } from '../../legal/forms/components/FormFooter';
import { FormHeader } from '../../legal/forms/components/FormHeader';
import { UserAddressSchema } from 'validation/legal/formSchemas';

interface Props {
  data?: UserAddressFormEntity;
  onClose: (e: MouseEventHandler) => void;
}

export const UserAddressForm = ({ data, onClose }: Props) => {
  const { handleSubmit, control, reset, getValues } = useForm<UserAddressFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(UserAddressSchema),
  });

  const [disabled, setDisabled] = useState(!!data);

  const [addressLiving, setAddressLiving] = useState(data?.addressLiving);
  const [addressRegister, setAddressRegister] = useState(data?.addressRegister);

  useEffect(() => {}, [addressLiving, addressRegister]);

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
    setAddressLiving(getValues('addressLiving'));
    setAddressRegister(getValues('addressRegister'));

    setDisabled(true);
  };

  const handleClose = (event) => {
    if (addressLiving || addressRegister) {
      setDisabled(true);
      reset({ addressLiving: addressLiving || '', addressRegister: addressRegister || '' });
    } else {
      onClose(event);
    }
  };

  const handleFalseDisabled = () => {
    setDisabled(false);
  };

  return (
    <FormWrapper>
      <FormHeader>Адрес</FormHeader>
      <Box
        component="form"
        onSubmit={handleSubmit(submitForm)}
        sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}
      >
        <CommonTextField control={control} name="addressRegister" disabled={disabled} />
        <CommonTextField control={control} name="addressLiving" disabled={disabled} />

        <FormFooter
          onCancel={handleClose}
          isFilled={disabled}
          enableForm={handleFalseDisabled}
          onSave={handleSave}
        />
      </Box>
    </FormWrapper>
  );
};

export default UserAddressForm;
