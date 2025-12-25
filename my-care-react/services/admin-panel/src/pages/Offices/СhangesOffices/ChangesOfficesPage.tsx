import {
  Alert,
  Box,
  Button,
  CircularProgress,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Typography,
} from '@mui/material';
import { useState } from 'react';
import { NavLink } from 'react-router-dom';
import { useDeleteOfficeMutation, useGetInfoQuery } from 'redux/service/NewsApi';
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { IError } from '../Form/StepThreeOffices/StepThreeOffices';
import style from '../Offices.module.scss';
import { IOffices } from '../types/TypesOffices';

export const ChangesOfficesPage = () => {
  const { data, isError, isLoading } = useGetInfoQuery('offices');
  const [deleteOffice] = useDeleteOfficeMutation();
  const [error, setError] = useState<IError>();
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
  const deleteOfficeNow = async (id: string) => {
    try {
      await deleteOffice(id).unwrap();
    } catch (error) {
      setError(error);
    }
  };
  if (error) return <Box>{error.status}</Box>;
  return (
    <Box className={style.offices} component="div">
      <Typography variant="h6">Изменения офиса компании</Typography>
      <NavLink to={adminPanelRoutes.officesPage}>Добавить новый офис</NavLink>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Название города</TableCell>
              <TableCell>Название офиса</TableCell>
              <TableCell>{null}</TableCell>
              <TableCell>{null}</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {data?.map((row: IOffices) => (
              <TableRow key={row.id}>
                <TableCell>{row.city.name}</TableCell>
                <TableCell>{row.office_name}</TableCell>
                <TableCell style={{ display: 'flex', justifyContent: 'center' }}>
                  <NavLink
                    style={{
                      padding: '8px 16px',
                      backgroundColor: '#9c27b0',
                      color: 'white',
                      textDecoration: 'none',
                      borderRadius: '4px',
                      textAlign: 'center',
                    }}
                    to={`/admin-panel/changes-offices/${row.id}`}
                  >
                    Изменить
                  </NavLink>
                </TableCell>
                <TableCell>
                  <Button onClick={() => deleteOfficeNow(row.id)}>Удалить офис</Button>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );
};
