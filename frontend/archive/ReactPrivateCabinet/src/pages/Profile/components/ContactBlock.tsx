import { type Control, useFieldArray } from 'react-hook-form';
import { CommonTextField, PhoneNumberField } from './UI';
import { Button, Typography } from '@mui/material';
import { Wrapper } from 'components/UI/elements';
import s from './styles/block.module.css';

type Props = {
  control: Control;
};

export const ContactBlock = ({ control }: Props) => {
  const { fields, append } = useFieldArray({ control, name: 'numbers' });

  const handleClick = () => {
    append({ name: 'numbers' });
  };
  return (
    <Wrapper component="section" className={s.section}>
      <header className={s.header}>
        <Typography variant="h4">Контактные данные</Typography>
      </header>
      <main className={s.form}>
        <CommonTextField control={control} name="email" />

        {fields.map((number, i) => (
          <PhoneNumberField key={number.id} control={control} name={`phoneNumber#${i}`} />
        ))}

        <footer>
          <Button role="button" variant="contained" onClick={handleClick}>
            Добавить номер
          </Button>
        </footer>
      </main>
    </Wrapper>
  );
};
