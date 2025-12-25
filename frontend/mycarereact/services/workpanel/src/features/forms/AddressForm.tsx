import { FC } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';
import { UserAddressSchema } from '../../entities/user/schemas';
import { TUserAddressForm, FieldName, Field } from '../../entities/user/types';
import { FormFooter } from '../../shared/components';
import { Input } from '../../shared/ui';
import { Typography } from '@mui/material';
import { fields, optionalFieldsPost, optionalFieldsRegistration } from '../../entities/user/const';
import {
  createHandleInputChange,
  createHandleNumberInputChange,
} from '../../entities/user/utils/validationHelpers';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserAddressForm) => void;
  defaultValues?: TUserAddressForm;
}

const AddressForm: FC<IProps> = ({ onSubmit, onCancel, defaultValues }) => {
  const { control, handleSubmit, trigger, setError, setValue } = useForm<TUserAddressForm>({
    mode: 'all',
    resolver: zodResolver(UserAddressSchema),
    defaultValues,
  });

  const onSaveData: SubmitHandler<TUserAddressForm> = async (data) => {
    const isFormValid = await trigger();
    if (!isFormValid) return;
    onSubmit(data);
  };

  const handleInputChange = createHandleInputChange(setError, setValue);
  const handleNumberInputChange = createHandleNumberInputChange(setError, setValue);

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Typography sx={{ fontWeight: 'bold', fontSize: 16, mt: 4, mb: 2 }}>
        Адрес проживания
      </Typography>
      {fields.slice(0, 7).map((field) => (
        <Input
          key={field.name}
          name={field.name}
          control={control}
          rules={optionalFieldsPost.includes(field.name) ? { required: false } : undefined}
          InputProps={{
            onChange: field.isNumber
              ? handleNumberInputChange(field.name, field.label)
              : handleInputChange(field.name, field.label),
          }}
        />
      ))}
      <Typography sx={{ fontWeight: 'bold', fontSize: 16, mt: 4, mb: 2 }}>
        Адрес регистрации
      </Typography>
      {fields.slice(7).map((field) => (
        <Input
          key={field.name}
          name={field.name}
          control={control}
          rules={optionalFieldsRegistration.includes(field.name) ? { required: false } : undefined}
          InputProps={{
            onChange: field.isNumber
              ? handleNumberInputChange(field.name, field.label)
              : handleInputChange(field.name, field.label),
          }}
        />
      ))}
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default AddressForm;
