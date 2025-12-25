import { FC, memo } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';

import { BasisDocumentTypeToggle, FormFooter } from '../../shared/components';
import { CommonDatePicker, Input } from '../../shared/ui';
import { BasisDocumentSchema, TBasisDocumentForm } from '../../entities/company';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TBasisDocumentForm) => void;
}

const BasisDocumentForm: FC<IProps> = ({ onSubmit, onCancel }) => {
  const { control, handleSubmit, trigger } = useForm<TBasisDocumentForm>({
    mode: 'all',
    resolver: zodResolver(BasisDocumentSchema),
  });

  const onSaveData: SubmitHandler<TBasisDocumentForm> = async (data) => {
    const isFormValid = await trigger([
      'basisType',
      'basisStartDate',
      'basisEndDate',
      'basisNumber',
    ]);

    if (!isFormValid) return;
    onSubmit(data);
  };

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input name='basisNumber' control={control} />
      <BasisDocumentTypeToggle name='basisType' control={control} />
      <CommonDatePicker
        controller={{ name: 'basisStartDate', control }}
        picker={{ disableFuture: true }}
      />
      <CommonDatePicker
        controller={{ name: 'basisEndDate', control }}
        picker={{ disablePast: true }}
      />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(BasisDocumentForm);
