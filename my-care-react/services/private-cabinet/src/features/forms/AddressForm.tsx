import { FC } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';

import { TUserAddressForm, UserAddressSchema } from 'entities/user';
import { FormFooter } from 'shared/components';
import { Input } from 'shared/ui';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserAddressForm) => void;
  defaultValues?: TUserAddressForm;
}

const AddressForm: FC<IProps> = ({ onSubmit, onCancel, defaultValues }) => {
  const { control, handleSubmit, trigger } = useForm<TUserAddressForm>({
    mode: 'all',
    resolver: zodResolver(UserAddressSchema),
    defaultValues,
  });

  const onSaveData: SubmitHandler<TUserAddressForm> = async (data) => {
    const isFormValid = await trigger(['addressLiving', 'addressRegister']);

    if (!isFormValid) return;
    onSubmit(data);
  };
  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input name="addressLiving" control={control} />
      <Input name="addressRegister" control={control} />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default AddressForm;
