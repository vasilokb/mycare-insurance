import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import styles from '../stepStyles.module.scss';
import { DatePicker, Input, PhoneNumberField } from '@packages/shared/src/components';

interface IProps {
  moveForward: () => void;
}

export const StepOneEmployee = ({ moveForward }: IProps) => {
  const { control } = useFormContext();

  return (
    <Box className={styles.stepContainer}>
      <Box sx={{ width: '500px', margin: '0 auto' }}>
        <Typography variant='h6'>Персональные данные</Typography>
        <Box className={styles.fieldContainer}>
          <Input name='lastName' control={control} />
        </Box>
        <Box className={styles.fieldContainer}>
          <Input name='firstName' control={control} />
        </Box>
        <Box className={styles.fieldContainer}>
          <Input name='middleName' control={control} rules={{ required: false }} />
        </Box>
        <Box className={styles.fieldContainer}>
          <DatePicker controller={{ name: 'dateOfBirth', control }} />
        </Box>
        <Box className={styles.fieldContainer}>
          <PhoneNumberField name='phone' control={control} />
        </Box>
        <Box sx={{ display: 'flex', justifyContent: 'flex-end', marginRight: '22px' }}>
          <Button type='button' variant='outlined' onClick={moveForward}>
            Продолжить
          </Button>
        </Box>
      </Box>
    </Box>
  );
};
