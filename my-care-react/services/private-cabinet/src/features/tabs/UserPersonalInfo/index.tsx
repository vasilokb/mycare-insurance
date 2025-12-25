import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import { TUser, TUserInfoForm, useUsers } from 'entities/user';
import { UserInfoForm } from 'features/forms';

import s from './UserPersonalInfo.module.scss';

interface IProps {
  isLegalUser?: boolean;
}

const UserPersonalInfo: FC<IProps> = ({ isLegalUser = false }) => {
  const [isEditing, setIsEditing] = useState<boolean>(false);
  const { user, onUpdateUser } = useUsers();

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TUserInfoForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
    if (!data) return;

    const { email, gender, lastName, firstName, middleName, phoneNumber, dateOfBirth } = data;

    onUpdateUser({
      email,
      phone: phoneNumber,
      user_id: {
        ...user?.user_id,
        birth_date: dateOfBirth.toDateString(),
        gender,
        first_name: firstName,
        last_name: lastName,
        middle_name: middleName,
      },
    } as TUser);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <UserInfoForm
          defaultValues={{
            dateOfBirth: new Date((user as TUser)?.user_id?.birth_date),
            firstName: (user as TUser)?.user_id?.first_name,
            lastName: (user as TUser)?.user_id?.last_name,
            middleName: (user as TUser)?.user_id?.middle_name,
            gender: (user as TUser)?.user_id?.gender,
            email: (user as TUser)?.email,
            phoneNumber: (user as TUser)?.phone,
            position: '',
          }}
          isLegalUser={isLegalUser}
          onSubmit={onSaveData}
          onCancel={onCancelEditing}
        />
      ) : (
        <>
          <Typography>Имя: {(user as TUser)?.user_id?.first_name}</Typography>
          <Typography>Фамилия: {(user as TUser)?.user_id?.last_name}</Typography>
          <Typography>Отчество: {(user as TUser)?.user_id?.middle_name ?? 'Отсутвует'}</Typography>
          <Typography>Дата рождения: {(user as TUser)?.user_id?.birth_date}</Typography>
          <Typography>Пол: {(user as TUser)?.user_id?.gender}</Typography>
          {isLegalUser && <Typography>Должность</Typography>}
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default UserPersonalInfo;
