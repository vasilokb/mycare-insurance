import { useForm } from 'react-hook-form';
import { CommonCheckboxField, CommonTextField } from '../UI';
import { useContext, useState } from 'react';
import { Button, Typography } from '@mui/material';
import { DialogContext } from 'components/DialogProvider';
import { Wrapper } from 'components/UI/elements';
import type { ProfileFormEntity } from 'validation/types/schemas';
import s from '../styles/dialog.module.css';

export const NewAddress = () => {
  const { control } = useForm<ProfileFormEntity>();
  const [isChecked, setIsChecked] = useState(false);
  const {
    handlers: [, handleClose],
  } = useContext(DialogContext);
  return (
    <>
      <Wrapper className={s.wrapper}>
        <section>
          <Typography variant="h4">Адрес регистрации</Typography>
          <main className={s.main}>
            <CommonTextField control={control} name="country" />
            <CommonTextField control={control} name="region" />
            <CommonTextField control={control} name="district" />
            <CommonTextField control={control} name="locality" />
            <CommonTextField control={control} name="street" />
            <CommonTextField control={control} name="house" />
            <CommonTextField control={control} name="entrance" />
            <CommonTextField control={control} name="apartment" />
            <div onClick={() => setIsChecked(!isChecked)}>
              <CommonCheckboxField control={control} name="sameAddress" />
            </div>
          </main>
        </section>
        {isChecked && (
          <section>
            <Typography variant="h4">Адрес проживания</Typography>
            <main className={s.main}>
              <CommonTextField control={control} name="country" />
              <CommonTextField control={control} name="region" />
              <CommonTextField control={control} name="district" />
              <CommonTextField control={control} name="locality" />
              <CommonTextField control={control} name="street" />
              <CommonTextField control={control} name="house" />
              <CommonTextField control={control} name="entrance" />
              <CommonTextField control={control} name="apartment" />
            </main>
          </section>
        )}
      </Wrapper>
      <footer className={s.footer}>
        <Button variant="outlined" onClick={handleClose}>
          Отмена
        </Button>
        <Button variant="contained" onClick={handleClose}>
          Обновить
        </Button>
      </footer>
    </>
  );
};
