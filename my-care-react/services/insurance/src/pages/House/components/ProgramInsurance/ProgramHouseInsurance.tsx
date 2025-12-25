import { Button } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { SyntheticEvent } from 'react';
import styles from './ProgramHouseInsuranca.module.scss';

export const ProgramHouseInsurance = () => {
  const { setValue, watch } = useFormContext();
  const program = watch('program');

  const handleClick = ({ target }: SyntheticEvent<HTMLFieldSetElement>) => {
    setValue(
      'program',
      ((target as HTMLElement).closest('button')?.querySelector('.id') as HTMLElement).innerText ||
        watch('program')
    );
  };

  return (
    <fieldset className={styles.containerProgram} role="radiogroup" onClick={handleClick}>
      <Button
        role="radio"
        sx={{
          justifyContent: 'space-between',
        }}
        variant={program === 'БАЗОВАЯ, РУБ.' ? 'contained' : 'outlined'}
      >
        <span className="id">Базовая, руб.</span>
        <span>50,000,000</span>
      </Button>
      <Button
        role="radio"
        sx={{
          justifyContent: 'space-between',
        }}
        variant={program === 'ПОЛНАЯ, РУБ.' ? 'contained' : 'outlined'}
      >
        <span className="id">Полная, руб.</span>
        <span>105,000,000</span>
      </Button>
      <Button
        role="radio"
        sx={{
          justifyContent: 'space-between',
          marginBottom: '24px',
        }}
        variant={program === 'МАКСИМАЛЬНАЯ, РУБ.' ? 'contained' : 'outlined'}
      >
        <span className="id">Максимальная, руб.</span>
        <span>170,000,000</span>
      </Button>
    </fieldset>
  );
};
