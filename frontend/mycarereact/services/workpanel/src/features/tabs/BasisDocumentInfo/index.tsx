import { FC, useState } from 'react';
import { Button, Typography } from '@mui/material';

import { TBasisDocumentForm } from 'entities/company';
import { BasisDocumentForm } from 'features/forms';

import s from './BasisDocumentInfo.module.scss';

const BasisDocumentInfo: FC = () => {
  const [isEditing, setIsEditing] = useState<boolean>(false);

  const onCancelEditing = () => {
    setIsEditing(false);
  };

  const onSaveData = (data: TBasisDocumentForm) => {
    // #TODO сохранять данные когда бэк будет
    setIsEditing(!data);
  };

  return (
    <div className={s.paper}>
      {isEditing ? (
        <BasisDocumentForm onSubmit={onSaveData} onCancel={onCancelEditing} />
      ) : (
        <>
          <Typography>Тип документа</Typography>
          <Typography>Номер документа</Typography>
          <Typography>Дата выдачи</Typography>
          <Typography>Срок действия</Typography>
          <Button onClick={() => setIsEditing(true)}>Изменить</Button>
        </>
      )}
    </div>
  );
};

export default BasisDocumentInfo;
