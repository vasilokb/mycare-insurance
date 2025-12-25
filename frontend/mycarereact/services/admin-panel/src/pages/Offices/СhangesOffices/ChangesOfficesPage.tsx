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
import { adminPanelRoutes } from 'shared/utils/routes/adminPanel';
import { IError } from '../Form/StepThreeOffices/StepThreeOffices';
import style from '../Offices.module.scss';
import { useDeleteOfficeMutation } from '@packages/shared/src/entities/info/api';
import { IOffice } from '@packages/shared/src/entities/info/types';
import { useOffices } from '../../../../../host/src/entities/info';

export const ChangesOfficesPage = () => {
  const { offices, isError, isLoading } = useOffices();
  const [deleteOffice] = useDeleteOfficeMutation();
  const [error, setError] = useState<IError>();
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
  const deleteOfficeNow = async (id: string) => {
    try {
      await deleteOffice(id).unwrap();
    } catch (error) {
      setError(error);
    }
  };
  if (error) return <Box>{error.status}</Box>;
  return (
    <Box className={style.offices} component='div'>
      <Typography variant='h6'>Изменения офиса компании</Typography>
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
            {offices?.map((row: IOffice) => (
              <TableRow key={row.officeId}>
                <TableCell>{row.city.name}</TableCell>
                <TableCell>{row.officeName}</TableCell>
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
                    to={`/admin-panel/changes-offices/${row.officeId}`}
                  >
                    Изменить
                  </NavLink>
                </TableCell>
                <TableCell>
                  <Button onClick={() => deleteOfficeNow(row.officeId)}>Удалить офис</Button>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );
};
