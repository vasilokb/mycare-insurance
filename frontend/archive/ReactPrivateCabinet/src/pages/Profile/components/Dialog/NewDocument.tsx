import { useForm } from 'react-hook-form';
import { CommonDatePicker, CommonTextField } from '../UI';
import { Button, Typography } from '@mui/material';
import { useContext } from 'react';
import { DialogContext } from 'components/DialogProvider';
import type { ProfileFormEntity } from 'validation/types/schemas';
import s from '../styles/dialog.module.css';

export const NewDocument = () => {
  const {
    handlers: [, handleClose],
  } = useContext(DialogContext);
  const { control } = useForm<ProfileFormEntity>();

  return (
    <>
      <section>
        <Typography variant="h4">Личные данные</Typography>
        <main className={s.main}>
          <CommonTextField control={control} name="lastName" />
          <CommonTextField control={control} name="firstName" />
          <CommonTextField control={control} name="middleName" />
        </main>
      </section>
      <section>
        <Typography variant="h4">Паспортные данные</Typography>
        <main className={s.main}>
          <CommonTextField control={control} name="documentSeries" />
          <CommonTextField control={control} name="documentNumber" />
          <div className={s.dates}>
            <CommonDatePicker control={control} name="issuedDate" />
            <CommonDatePicker control={control} name="documentDuration" />
          </div>
        </main>
      </section>
      <footer className={s.footer}>
        <Button variant="outlined" onClick={handleClose}>
          Отмена
        </Button>
        <Button variant="contained" onClick={handleClose}>
          Добавить
        </Button>
      </footer>
    </>
  );
};
