import { FC, FormEventHandler, memo } from 'react';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';

import { GenderToggle, FormFooter } from 'shared/components';
import { TUserInfoForm, UserInfoSchema } from 'entities/user';
import { CommonDatePicker, Input } from 'shared/ui';

interface IProps {
  onCancel: () => void;
  onSubmit: (data: TUserInfoForm) => void;
  isLegalUser?: boolean;
  defaultValues: TUserInfoForm;
}

const UserInfoForm: FC<IProps> = ({ onSubmit, onCancel, isLegalUser = false, defaultValues }) => {
  const { control, getValues, trigger } = useForm<TUserInfoForm>({
    mode: 'all',
    resolver: zodResolver(UserInfoSchema),
    defaultValues,
  });

  const onSaveData: FormEventHandler<HTMLFormElement> = async (event) => {
    event.preventDefault();
    const valuesForTrigger = [
      'dateOfBirth',
      'firstName',
      'lastName',
      'gender',
    ] as (keyof TUserInfoForm)[];
    isLegalUser && valuesForTrigger.push('position');
    const isFormValid = await trigger(valuesForTrigger);

    if (!isFormValid) return;

    const data = getValues();
    onSubmit(data);
  };

  return (
    <form onSubmit={onSaveData}>
      <Input name="firstName" control={control} />
      <Input name="lastName" control={control} />
      <Input name="middleName" rules={{ required: false }} control={control} />
      {isLegalUser && <Input rules={{ required: isLegalUser }} name="position" control={control} />}
      <CommonDatePicker controller={{ name: 'dateOfBirth', control }} />
      <GenderToggle name="gender" control={control} />
      <FormFooter onCancel={onCancel} />
    </form>
  );
};

export default memo(UserInfoForm);
