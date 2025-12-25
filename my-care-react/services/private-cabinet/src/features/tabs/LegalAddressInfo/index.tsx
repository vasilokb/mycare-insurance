import { FC, useState } from 'react';

import s from './LegalAddressInfo.module.scss';
import { Button, Typography } from '@mui/material';
import { CompanyAddressForm } from 'features/forms';
import { TCompanyAddressForm } from 'entities/company';

const LegalAddressInfo: FC = () => {
  const [isEditing, setIsEditing] = useState<boolean>(false);

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TCompanyAddressForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <CompanyAddressForm onSubmit={onSaveData} onCancel={onCancelEditing} />
      ) : (
        <>
          <Typography>Страна</Typography>
          <Typography>Регион</Typography>
          <Typography>Район</Typography>
          <Typography>Город</Typography>
          <Typography>Улица</Typography>
          <Typography>Дом</Typography>
          <Typography>Подъезд</Typography>
          <Typography>Квартира</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default LegalAddressInfo;
