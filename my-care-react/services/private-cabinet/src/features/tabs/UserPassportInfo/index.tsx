import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import { TUser, TUserDocumentForm, useUsers } from 'entities/user';
import { PassportForm } from 'features/forms';

import s from './UserPassportInfo.module.scss';

const convertFormDataToUser = (data: TUserDocumentForm): Partial<TUser['user_id']> => ({
  passport_department: data.issuedBy,
  passport_issue_date: data.issuedDate.toDateString(),
  passport_number: data.documentNumber,
  passport_series: data.documentSeries,
  passport_validity_date: data.expirationDate.toDateString(),
});
const convertUserToFormData = (data: Partial<TUser['user_id']>): TUserDocumentForm => ({
  issuedBy: data.passport_department,
  issuedDate: new Date(data.passport_issue_date),
  documentNumber: data.passport_number,
  documentSeries: data.passport_series,
  expirationDate: new Date(data.passport_validity_date),
});

const UserPassportInfo: FC = () => {
  const [isEditing, setIsEditing] = useState<boolean>(false);
  const { user, onUpdateUser } = useUsers();

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TUserDocumentForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
    onUpdateUser({
      user_id: { ...user?.user_id, ...convertFormDataToUser(data) },
    } as TUser);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <PassportForm
          defaultValues={convertUserToFormData((user as TUser)?.user_id)}
          onSubmit={onSaveData}
          onCancel={onCancelEditing}
        />
      ) : (
        <>
          <Typography>Серия: {(user as TUser)?.user_id?.passport_series}</Typography>
          <Typography>Номер: {(user as TUser)?.user_id?.passport_number}</Typography>
          <Typography>Дата выдачи: {(user as TUser)?.user_id?.passport_issue_date}</Typography>
          <Typography>Срок действия: {(user as TUser)?.user_id?.passport_validity_date}</Typography>
          <Typography>Кем выдан: {(user as TUser)?.user_id?.passport_department}</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default UserPassportInfo;
