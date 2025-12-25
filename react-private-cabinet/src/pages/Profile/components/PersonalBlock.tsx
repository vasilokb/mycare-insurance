import type { Control } from 'react-hook-form';
import { CommonDatePicker, CommonTextField } from './UI';
import { Wrapper } from 'components/UI/elements';
import { Typography } from '@mui/material';
import s from './styles/block.module.css';

type Props = {
  control: Control;
};

// TODO add gender option
export const PersonalBlock = ({ control }: Props) => {
  return (
    <Wrapper component="section" className={s.section}>
      <header className={s.header}>
        <Typography variant="h4">Личные данные</Typography>
      </header>
      <main className={s.form}>
        <CommonTextField control={control} name="firstName" />
        <CommonTextField control={control} name="lastName" />
        <CommonTextField control={control} name="middleName" />
        {/* TODO here goes gender */}
        <CommonDatePicker control={control} name="birthDate" />
      </main>
    </Wrapper>
  );
};
