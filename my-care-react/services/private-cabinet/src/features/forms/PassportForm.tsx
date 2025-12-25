import { FC, memo } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';

import { TUserDocumentForm, UserDocumentSchema } from 'entities/user';
import { FormFooter } from 'shared/components';
import { CommonDatePicker, Input } from 'shared/ui';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserDocumentForm) => void;
  defaultValues?: TUserDocumentForm;
}

const PassportForm: FC<IProps> = ({ onSubmit, onCancel, defaultValues }) => {
  const { control, handleSubmit, trigger } = useForm<TUserDocumentForm>({
    mode: 'all',
    resolver: zodResolver(UserDocumentSchema),
    defaultValues,
  });

  const onSaveData: SubmitHandler<TUserDocumentForm> = async (data) => {
    const isFormValid = await trigger([
      'expirationDate',
      'issuedDate',
      'documentSeries',
      'documentNumber',
    ]);

    if (!isFormValid) return;
    onSubmit(data);
  };

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input name="documentSeries" control={control} />
      <Input name="documentNumber" control={control} />
      <Input name="issuedBy" control={control} />
      <CommonDatePicker
        controller={{ name: 'issuedDate', control }}
        picker={{ disableFuture: true }}
      />
      <CommonDatePicker
        controller={{ name: 'expirationDate', control }}
        picker={{ disablePast: true }}
      />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(PassportForm);
