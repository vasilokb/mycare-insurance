import { Box, Typography } from '@mui/material';
import style from './Vacancy.module.scss';
import { FormVacancies } from './Form/FormVacancy';
import { useParams } from 'react-router-dom';
import { useGetVacanciesQuery } from '@packages/shared/src/entities/info';
import { useEffect, useState } from 'react';
import { IVacancy } from '@packages/shared/src/entities/info/types';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { CenteredMessage } from './components/CenteredMessage/CenteredMessage';

export const EditingVacancy = () => {
  const { id } = useParams<{ id: string }>();
  const { data: allVacancies, isLoading, isError, error } = useGetVacanciesQuery();
  const [vacancyToEdit, setVacancyToEdit] = useState<IVacancy | undefined>(undefined);

  useEffect(() => {
    if (allVacancies && id) {
      const foundVacancy = allVacancies.find((vacancy) => vacancy.vacancyId === id);
      setVacancyToEdit(foundVacancy);
    }
  }, [allVacancies, id]);

  if (isLoading) {
    return (
      <AdminPanel>
        <CenteredMessage isLoading message='Загрузка данных вакансии...' />
      </AdminPanel>
    );
  }

  if (isError) {
    return (
      <AdminPanel>
        <CenteredMessage isError error={error} message='Ошибка при загрузке данных вакансии' />
      </AdminPanel>
    );
  }

  if (!vacancyToEdit) {
    return (
      <AdminPanel>
        <CenteredMessage message='Вакансия не найдена.' />
      </AdminPanel>
    );
  }

  return (
    <AdminPanel>
      <Box className={style.pages} component='div'>
        <Typography variant='h6'>Редактирование вакансии</Typography>
        <FormVacancies vacancy={vacancyToEdit} method='PUT' />
      </Box>
    </AdminPanel>
  );
};
