import { Button } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import styles from './ProgramHouseInsuranca.module.scss';

export const ProgramHouseInsurance = () => {
  const { setValue, watch } = useFormContext();
  const program = watch('program');

  const handleClick = (value: string) => {
    setValue('program', value);
  };

  return (
    <fieldset className={styles.containerProgram} role='radiogroup'>
      <Button
        role='radio'
        sx={{ justifyContent: 'space-between' }}
        variant={program === 'БАЗОВАЯ, РУБ.' ? 'contained' : 'outlined'}
        onClick={() => handleClick('БАЗОВАЯ, РУБ.')}
      >
        <span>Базовая, руб.</span>
        <span>50,000,000</span>
      </Button>

      <Button
        role='radio'
        sx={{ justifyContent: 'space-between' }}
        variant={program === 'ПОЛНАЯ, РУБ.' ? 'contained' : 'outlined'}
        onClick={() => handleClick('ПОЛНАЯ, РУБ.')}
      >
        <span>Полная, руб.</span>
        <span>105,000,000</span>
      </Button>

      <Button
        role='radio'
        sx={{ justifyContent: 'space-between', marginBottom: '24px' }}
        variant={program === 'МАКСИМАЛЬНАЯ, РУБ.' ? 'contained' : 'outlined'}
        onClick={() => handleClick('МАКСИМАЛЬНАЯ, РУБ.')}
      >
        <span>Максимальная, руб.</span>
        <span>170,000,000</span>
      </Button>
    </fieldset>
  );
};
