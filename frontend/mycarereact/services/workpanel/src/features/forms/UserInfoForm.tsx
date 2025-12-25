import { FC, FormEventHandler, memo } from 'react';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { GenderToggle, FormFooter } from '../../shared/components';
import { TUserInfoForm } from '../../entities/user/types';
import { UserInfoSchema } from '../../entities/user/schemas';
import { CommonDatePicker, Input } from '../../shared/ui';
import { inputFields } from '../../entities/user/const';
import { createHandleNameInputChange } from '../../entities/user/utils/validationHelpers';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserInfoForm) => void;
  defaultValues: TUserInfoForm;
}

const UserInfoForm: FC<IProps> = ({ onSubmit, onCancel, defaultValues }) => {
  const { control, getValues, trigger, setValue, setError } = useForm<TUserInfoForm>({
    mode: 'all',
    resolver: zodResolver(UserInfoSchema),
    defaultValues,
  });

  const onSaveData: FormEventHandler<HTMLFormElement> = async (event) => {
    event.preventDefault();

    ['firstName', 'lastName', 'middleName'].forEach((field) => {
      const val = getValues(field as keyof TUserInfoForm);
      if (typeof val === 'string') {
        setValue(field as keyof TUserInfoForm, val.trim());
      }
    });

    const valuesForTrigger: (keyof TUserInfoForm)[] = [
      'dateOfBirth',
      'firstName',
      'lastName',
      'middleName',
      'gender',
    ];

    const isFormValid = await trigger(valuesForTrigger);
    if (!isFormValid) return;
    const data = getValues();
    onSubmit(data);
  };

  const handleNameInput = createHandleNameInputChange(setError, setValue);

  return (
    <form onSubmit={onSaveData}>
      {inputFields.map(({ name, required }) => (
        <Input
          key={name}
          name={name}
          control={control}
          rules={{ required }}
          InputProps={{ onChange: handleNameInput(name as keyof TUserInfoForm) }}
        />
      ))}
      <CommonDatePicker
        controller={{ name: 'dateOfBirth', control }}
        minDate={new Date(1910, 0, 1)}
      />
      <GenderToggle name='gender' control={control} />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(UserInfoForm);
