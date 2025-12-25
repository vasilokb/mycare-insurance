import { Button } from '@mui/material';
import type { SyntheticEvent } from 'react';
import { Legend } from '../Legend';
import s from './Program.module.css';
import { useFormContext } from 'react-hook-form';
import { CLASSIC_SERVICES, MAXIMUM_SERVICES } from '../../../Info/const';

export const Program = () => {
  const { setValue, watch } = useFormContext();
  const program = watch('program');

  const handleClick = ({ target }: SyntheticEvent<HTMLFieldSetElement>) => {
    if (!(target instanceof HTMLButtonElement)) return;

    setValue('program', target.innerText);
    for (const { name } of CLASSIC_SERVICES) {
      setValue(name, target.innerText !== 'BASIC');
    }
    for (const { name } of MAXIMUM_SERVICES) {
      setValue(name, target.innerText === 'MAXIMUM');
    }
  };

  return (
    <section>
      <Legend>Выберите пакет страхования</Legend>
      <fieldset
        className={s.program}
        onClick={handleClick}
        onKeyDown={handleClick}
        role="radiogroup"
      >
        <Button role="radio" variant={program === 'BASIC' ? 'contained' : 'outlined'}>
          BASIC
        </Button>
        <Button role="radio" variant={program === 'CLASSIC' ? 'contained' : 'outlined'}>
          CLASSIC
        </Button>
        <Button role="radio" variant={program === 'MAXIMUM' ? 'contained' : 'outlined'}>
          MAXIMUM
        </Button>
      </fieldset>
    </section>
  );
};
