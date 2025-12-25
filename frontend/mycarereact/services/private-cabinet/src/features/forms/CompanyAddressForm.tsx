import { FC, memo } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';

import { FormFooter } from 'shared/components';
import { Input } from 'shared/ui';
import { CompanyAddressSchema, TCompanyAddressForm } from 'entities/company';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TCompanyAddressForm) => void;
}

const CompanyAddressForm: FC<IProps> = ({ onSubmit, onCancel }) => {
  const { control, handleSubmit, trigger } = useForm<TCompanyAddressForm>({
    mode: 'all',
    resolver: zodResolver(CompanyAddressSchema),
  });

  const onSaveData: SubmitHandler<TCompanyAddressForm> = async (data) => {
    const isFormValid = await trigger();

    if (!isFormValid) return;
    onSubmit(data);
  };

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input name='country' control={control} />
      <Input name='region' control={control} />
      <Input name='district' control={control} />
      <Input name='city' control={control} />
      <Input name='street' control={control} />
      <Input name='house' control={control} />
      <Input name='entrance' control={control} />
      <Input name='office' control={control} />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(CompanyAddressForm);
