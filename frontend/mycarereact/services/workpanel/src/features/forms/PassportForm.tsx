import { FC, memo } from 'react';
import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, SubmitHandler } from 'react-hook-form';
import { TUserDocumentForm } from '../../entities/user/types';
import { UserDocumentSchema } from '../../entities/user/schemas';
import { FormFooter } from '../../shared/components';
import { CommonDatePicker, Input } from '../../shared/ui';
import { createHandleInputPassportChange } from '../../entities/user/utils/validationHelpers';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserDocumentForm) => void;
  defaultValues?: TUserDocumentForm;
}

const PassportForm: FC<IProps> = ({ onSubmit, onCancel, defaultValues }) => {
  const { control, handleSubmit, trigger, setValue, setError } = useForm<TUserDocumentForm>({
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

  const handleInputChange = createHandleInputPassportChange(setError, setValue);

  return (
    <form onSubmit={handleSubmit(onSaveData)}>
      <Input
        name='documentSeries'
        control={control}
        InputProps={{
          onChange: handleInputChange(
            'documentSeries',
            'Введите серию паспорта из 4 символов, используя цифры от 0 до 9.'
          ),
        }}
      />
      <Input
        name='documentNumber'
        control={control}
        InputProps={{
          onChange: handleInputChange(
            'documentNumber',
            'Введите номер паспорта из 6 символов, используя цифры от 0 до 9.'
          ),
        }}
      />
      <Input
        name='issuedBy'
        control={control}
        InputProps={{
          onChange: handleInputChange(
            'issuedBy',
            'Введите наименование организации до 100 символов, используя кириллицу, пробелы и цифры.'
          ),
        }}
      />
      <CommonDatePicker
        controller={{ name: 'issuedDate', control }}
        picker={{ disableFuture: true }}
        minDate={new Date(1991, 0, 1)}
      />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(PassportForm);
