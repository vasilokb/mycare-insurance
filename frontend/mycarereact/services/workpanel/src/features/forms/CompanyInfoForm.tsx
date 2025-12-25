import { FC, memo } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';

import { FormFooter } from 'shared/components';
import { Input } from 'shared/ui';
import { CompanyInfoSchema, TCompanyInfoForm } from 'entities/company';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TCompanyInfoForm) => void;
}

const CompanyInfoForm: FC<IProps> = ({ onSubmit, onCancel }) => {
  const { control, handleSubmit, trigger } = useForm<TCompanyInfoForm>({
    mode: 'all',
    resolver: zodResolver(CompanyInfoSchema),
  });

  const onSaveData: SubmitHandler<TCompanyInfoForm> = async (data) => {
    const isFormValid = await trigger([
      'INN',
      'KPP',
      'OGRN',
      'accountNumber',
      'bank',
      'fullName',
      'shortName',
    ]);

    if (!isFormValid) return;
    onSubmit(data);
  };

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input name='fullName' control={control} />
      <Input name='shortName' control={control} rules={{ required: false }} />
      <Input name='INN' control={control} />
      <Input name='KPP' control={control} />
      <Input name='OGRN' control={control} />
      <Input name='accountNumber' control={control} />
      <Input name='bank' control={control} />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(CompanyInfoForm);
