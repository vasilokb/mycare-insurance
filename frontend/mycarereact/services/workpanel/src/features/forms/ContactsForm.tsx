import { FC, type SyntheticEvent } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { Box } from '@mui/material';
import { useForm, SubmitHandler } from 'react-hook-form';
import { Input } from '../../shared/ui';
import { UserContactsSchema } from '../../entities/user/schemas';
import { TUserContactsForm } from '../../entities/user/types';
import { FormFooter } from '../../shared/components';
import {
  createHandleEmailInputChange,
  createHandlePhoneInputChange,
} from '../../entities/user/utils/validationHelpers';

interface Props {
  defaultValues?: TUserContactsForm;
  disabled?: boolean;
  onClose: (e: SyntheticEvent) => void;
  onSave: (values: TUserContactsForm) => void;
}

export const ContactsForm: FC<Props> = ({ defaultValues, onClose, onSave }) => {
  const {
    control,
    setValue,
    setError,
    handleSubmit,
    reset,
    getValues,
    formState: { errors, isValid },
  } = useForm<TUserContactsForm>({
    mode: 'all',
    defaultValues,
    resolver: zodResolver(UserContactsSchema),
  });

  const onFormSave: SubmitHandler<TUserContactsForm> = (data) => {
    onSave(data);
  };

  const onFormCancel = (e: SyntheticEvent) => {
    reset();
    onClose(e);
  };

  const handleEmailInput = createHandleEmailInputChange(setError, setValue)(
    'email',
    'Введите почтовый адрес в формате: имя@домен.'
  );
  const handlePhoneInput = createHandlePhoneInputChange(setError, setValue)(
    'phone',
    'Неверный формат номера. Введите ровно 10 цифр без пробелов и символов: только цифры от 0 до 9.'
  );

  return (
    <form onSubmit={handleSubmit(onFormSave)}>
      <Box sx={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
        <Input
          control={control}
          name='email'
          InputProps={{
            onChange: handleEmailInput,
          }}
        />
        <Input
          control={control}
          name='phone'
          InputProps={{
            onChange: handlePhoneInput,
          }}
        />
        <FormFooter
          onCancel={onFormCancel}
          disabled={
            !isValid || !!errors.phone || getValues('phone').replace(/\D/g, '').length <= 10
          }
        />
      </Box>
    </form>
  );
};

export default ContactsForm;
