import { Alert, Box, CircularProgress, Typography } from '@mui/material';
import { useGetOfficeQuery } from 'redux/service/NewsApi';
import style from '../Offices.module.scss';
import { useParams } from 'react-router-dom';
import { FormOffices } from '../Form/FormOffices';

export const OfficeChangePage = () => {
  const params = useParams();
  const { data, isError, isLoading } = useGetOfficeQuery(`offices/${params.idoffice}`);

  if (isLoading) {
    return (
      <Box className={style.offices} component="div">
        <CircularProgress />
      </Box>
    );
  }

  if (isError) {
    return (
      <Box className={style.offices} component="div">
        <Alert severity="error">Ошибка при загрузке данных офисов.</Alert>
      </Box>
    );
  }
  return (
    <Box className={style.offices} component="div">
      <Typography variant="h6">Изменения офиса компании</Typography>
      <FormOffices office={data} metod="PUT" />
    </Box>
  );
};
