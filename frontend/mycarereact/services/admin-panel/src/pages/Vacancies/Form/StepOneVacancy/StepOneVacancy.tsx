import { Box, Button, Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { CommonTextField } from 'shared/ui/FormFields/FormFields';
import { IVacancyProps } from 'pages/Vacancies/types/TypesVacancy';
import styles from '../stepStyles.module.scss';
import { STEPS } from 'pages/Vacancies/types/const';

export const StepOneVacancies = ({ moveForward }: IVacancyProps) => {
  const { control } = useFormContext();

  return (
    <Box className={styles.stepContainer}>
      <Typography variant='h6'>{STEPS[0]}</Typography>
      <Box className={styles.fieldContainer}>
        <CommonTextField
          name='title'
          control={control}
          rules={{ required: true }}
          label='Краткое название должности'
        />
      </Box>
      <Box className={styles.fieldContainer}>
        <CommonTextField
          name='descriptionShort'
          control={control}
          rules={{ required: true }}
          label='Описание вакансии'
          multiline
          rows={4}
        />
      </Box>
      <Box className={styles.navigationContainer}>
        <Button type='button' variant='outlined' onClick={moveForward}>
          Продолжить
        </Button>
      </Box>
    </Box>
  );
};
