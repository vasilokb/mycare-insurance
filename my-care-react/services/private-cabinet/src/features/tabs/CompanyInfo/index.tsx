import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import s from './CompanyInfo.module.scss';
import { CompanyInfoForm } from 'features/forms';
import { TCompanyInfoForm } from 'entities/company';

const CompanyInfo: FC = () => {
  const [isEditing, setIsEditing] = useState<boolean>(false);

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TCompanyInfoForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <CompanyInfoForm onSubmit={onSaveData} onCancel={onCancelEditing} />
      ) : (
        <>
          <Typography>Название</Typography>
          <Typography>Короткое Название</Typography>
          <Typography>ИНН</Typography>
          <Typography>ОГРН</Typography>
          <Typography>КПП</Typography>
          <Typography>Банк</Typography>
          <Typography>Номер счёта</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default CompanyInfo;
