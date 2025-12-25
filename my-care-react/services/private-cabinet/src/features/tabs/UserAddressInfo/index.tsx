import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import { TUserAddressForm, useUsers } from 'entities/user';
import { AddressForm } from 'features/forms';

import s from './UserAddressInfo.module.scss';

const UserAddressInfo: FC = () => {
  const [isEditing, setIsEditing] = useState<boolean>(false);
  const { user, onUpdateUser } = useUsers();

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TUserAddressForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
    onUpdateUser({ address_post: data.addressLiving, address_reg: data.addressRegister });
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <AddressForm
          onSubmit={onSaveData}
          onCancel={onCancelEditing}
          defaultValues={{ addressLiving: user?.address_post, addressRegister: user?.address_reg }}
        />
      ) : (
        <>
          <Typography>Адрес проживания: {user?.address_post}</Typography>
          <Typography>Адрес регистрации: {user?.address_reg}</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default UserAddressInfo;
