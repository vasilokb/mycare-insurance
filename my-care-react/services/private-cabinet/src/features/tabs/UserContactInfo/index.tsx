import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import { ContactsForm } from 'features/forms';
import { TUser, TUserContactsForm, useUsers } from 'entities/user';

import s from './UserContactInfo.module.scss';

const UserContactInfo: FC = () => {
  const [isEditing, setIsEditing] = useState(false);
  const { user, onUpdateUser } = useUsers();

  const onSaveData = (values: TUserContactsForm) => {
    setIsEditing(false);
    onUpdateUser({ email: values.email, phone: values.phones?.[0]?.phone ?? '' } as TUser);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <ContactsForm
          onSave={onSaveData}
          defaultValues={{ email: user?.email, phones: [{ phone: user?.phone, type: 'mob' }] }}
          onClose={() => setIsEditing(false)}
        />
      ) : (
        <>
          <Typography>Почта: {user?.email}</Typography>
          <Typography>Телефон: {user?.phone}</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default UserContactInfo;
