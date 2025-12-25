import { Box, Typography } from '@mui/material';
import style from './Vacancy.module.scss';
import { FormVacancies } from './Form/FormVacancy';
import { useParams } from 'react-router-dom';
import { useGetVacanciesQuery } from '@packages/shared/src/entities/info';
import { AdminPanel } from 'pages/AdminPanel/AdminPanel';
import { CenteredMessage } from './components/CenteredMessage/CenteredMessage';

export const AddingVacancy = () => {
  const { id } = useParams<{ id: string }>();

  const {
    data: vacancies,
    isLoading,
    isError,
    error,
  } = useGetVacanciesQuery(undefined, {
    skip: !id,
  });

  const vacancy = id ? vacancies?.find((v) => v.vacancyId === id) : undefined;

  let content;

  if (id && isLoading) {
    content = <CenteredMessage isLoading message='Загрузка данных вакансии...' />;
  } else if (id && isError) {
    content = (
      <CenteredMessage isError error={error} message='Ошибка при загрузке данных вакансии' />
    );
  } else if (id && !vacancy) {
    content = <CenteredMessage message='Вакансия не найдена.' />;
  } else {
    content = (
      <>
        <Typography variant='h6'>Добавление новой вакансии</Typography>
        <FormVacancies vacancy={vacancy} method={id ? 'PUT' : 'POST'} />
      </>
    );
  }

  return (
    <AdminPanel>
      <Box className={style.pages} component='div'>
        {content}
      </Box>
    </AdminPanel>
  );
};
