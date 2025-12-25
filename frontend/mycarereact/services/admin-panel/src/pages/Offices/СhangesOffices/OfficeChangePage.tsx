import { Alert, Box, CircularProgress, Typography } from '@mui/material';
import style from '../Offices.module.scss';
import { FormOffices } from '../Form/FormOffices';
import { useGetOfficesQuery } from '@packages/shared/src/entities/info/api';

export const OfficeChangePage = () => {
  const { data, isError, isLoading } = useGetOfficesQuery();

  if (isLoading) {
    return (
      <Box className={style.offices} component='div'>
        <CircularProgress />
      </Box>
    );
  }

  if (isError) {
    return (
      <Box className={style.offices} component='div'>
        <Alert severity='error'>Ошибка при загрузке данных офисов.</Alert>
      </Box>
    );
  }
  return (
    <Box className={style.offices} component='div'>
      <Typography variant='h6'>Изменения офиса компании</Typography>
      <FormOffices office={data} metod='PUT' />
    </Box>
  );
};
