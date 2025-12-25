import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonTextField } from 'shared/ui/FormFields/FormFields';
import { IVacancyProps } from 'pages/Vacancies/types/TypesVacancy';
import styles from '../stepStyles.module.scss';
import { STEPS } from 'pages/Vacancies/types/const';

export const StepTwoVacancies = ({ moveBackward, moveForward }: IVacancyProps) => {
  const { control } = useFormContext();

  return (
    <Box className={styles.stepContainer}>
      <Typography variant='h6'>{STEPS[1]}</Typography>
      <Box className={styles.fieldContainer}>
        <CommonTextField
          name='education'
          control={control}
          rules={{ required: true }}
          label='Образование'
          multiline
          rows={6}
        />
      </Box>
      <Box className={styles.fieldContainer}>
        <CommonTextField
          name='experience'
          control={control}
          rules={{ required: true }}
          label='Опыт работы'
          multiline
          rows={6}
        />
      </Box>
      <Box className={styles.fieldContainer}>
        <CommonTextField
          name='skills'
          control={control}
          rules={{ required: true }}
          label='Навыки'
          multiline
          rows={6}
        />
      </Box>
      <Box className={styles.navigationContainer}>
        <Button type='button' variant='outlined' onClick={moveBackward}>
          Назад
        </Button>
        <Button type='button' variant='outlined' onClick={moveForward}>
          Продолжить
        </Button>
      </Box>
    </Box>
  );
};
