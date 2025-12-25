import { FC, type SyntheticEvent } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box, Button, Container, Typography } from '@mui/material';
import { useForm, useFieldArray, SubmitHandler } from 'react-hook-form';

import { Input, PhoneNumberWithType } from 'shared/ui';
import { TUserContactsForm, UserContactsSchema } from 'entities/user';
import { FormFooter } from 'shared/components';

interface Props {
  defaultValues?: TUserContactsForm;
  disabled?: boolean;
  onClose: (e: SyntheticEvent) => void;
  onSave: (values: TUserContactsForm) => void;
}

export const ContactsForm: FC<Props> = ({ defaultValues, onClose, onSave }) => {
  const form = useForm<TUserContactsForm>({
    mode: 'all',
    defaultValues,
    resolver: zodResolver(UserContactsSchema),
  });
  const { fields, append, remove } = useFieldArray({
    control: form.control,
    name: 'phones',
  });

  const removeIdenticalPhones = (data: TUserContactsForm) => {
    // оставляем в сете массив в виде строки
    const phonesInSet = new Set(data.phones.map((item) => item.type + ':' + item.phone));
    const phones: { type?: string; phone?: string }[] = [];

    phonesInSet.forEach((item) => {
      // разъеденив мы снова получаем объект
      const phoneAsArr = item.split(':');
      phones.push({ type: phoneAsArr[0], phone: phoneAsArr[1] });
    });
    return phones;
  };

  const onFormSave: SubmitHandler<TUserContactsForm> = (data) => {
    // удаляем одинаковые телефоны (если тип тоже одинаковый)
    const phones = data.phones.length > 1 ? removeIdenticalPhones(data) : data.phones;

    const userContacts = { ...data, phones };
    onSave(userContacts);
  };

  const onFormCancel = (e: SyntheticEvent) => {
    form.reset();
    if (
      !form.formState.defaultValues ||
      (!form.formState.defaultValues.email && !form.formState.defaultValues.phones?.length)
    )
      onClose(e);
  };

  const onAddItem = () => {
    append({ phone: '', type: 'mob' });
  };

  const onRemoveItem = (index?: number | number[]) => {
    remove(index);
  };

  return (
    <form onSubmit={form.handleSubmit(onFormSave)}>
      <Box sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
        <Input control={form.control} name="email" />
        <Container disableGutters>
          {fields.map((el, index) => (
            <PhoneNumberWithType
              key={el.id}
              handleDelete={onRemoveItem}
              index={index}
              control={form.control}
            />
          ))}

          <Button role="button" variant="contained" onClick={onAddItem}>
            <Typography>Добавить номер</Typography>
          </Button>
        </Container>
        <FormFooter
          onCancel={onFormCancel}
          disabled={Object.values(form.formState.errors).length > 0}
        />
      </Box>
    </form>
  );
};

export default ContactsForm;
