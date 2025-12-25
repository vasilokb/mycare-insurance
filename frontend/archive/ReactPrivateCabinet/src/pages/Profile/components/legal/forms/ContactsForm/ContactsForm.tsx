import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Button, Container } from '@mui/material';
import { useState, type SyntheticEvent } from 'react';
import { useForm, FormProvider, useFieldArray } from 'react-hook-form';
import { ContactsSchema } from 'validation/commonFormSchemas';
import type { ContactsFormEntity } from 'validation/types/schemas';

import { FormWrapper } from '../components/FormWrapper';
import { FormHeader } from '../components/FormHeader';
import { CommonTextField, PhoneProfileInput } from 'pages/Profile/components/UI';
import { FormFooter } from '../components/FormFooter';

interface Props {
  data?: ContactsFormEntity;
  disabled?: boolean;
  onClose: (e: SyntheticEvent) => void;
}

export const ContactsForm = ({ data, onClose }: Props) => {
  const form = useForm<ContactsFormEntity>({
    mode: 'all',
    defaultValues: data,
    resolver: zodResolver(ContactsSchema),
  });
  const { fields, append, remove } = useFieldArray({
    control: form.control,
    name: 'phones',
  });
  const [disabled, setDisabled] = useState(!!data);

  const handleSave = () => {
    setDisabled(true);
    form.reset({ ...form.getValues() });
  };

  const handleCancel = (e: SyntheticEvent) => {
    form.reset();
    if (
      !form.formState.defaultValues ||
      (!form.formState.defaultValues.email && !form.formState.defaultValues.phones?.length)
    )
      onClose(e);
  };

  const handleFalseDisabled = () => {
    setDisabled(false);
  };
  const handleAdd = () => {
    append({ phone: null, type: null });
  };

  const removeItem = (index?: number | number[]) => {
    remove(index);
  };
  return (
    <FormProvider {...form}>
      <FormWrapper>
        <FormHeader>Контактные данные</FormHeader>
        <Box component="form" sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
          <CommonTextField control={form.control} name="email" disabled={disabled} />
          <Container disableGutters={true}>
            {fields.map((el, index) => (
              <PhoneProfileInput
                key={el.id}
                disabled={disabled}
                handleDelete={removeItem}
                index={index}
              />
            ))}

            <Button role="button" variant="contained" disabled={disabled} onClick={handleAdd}>
              Добавить номер
            </Button>
          </Container>
          <FormFooter
            onCancel={handleCancel}
            isFilled={disabled}
            enableForm={handleFalseDisabled}
            onSave={handleSave}
          />
        </Box>
      </FormWrapper>
    </FormProvider>
  );
};

export default ContactsForm;
