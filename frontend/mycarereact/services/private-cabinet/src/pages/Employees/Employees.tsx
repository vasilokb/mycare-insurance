import { FC, useEffect } from 'react';
import { Box, Button, CircularProgress, Divider, Typography } from '@mui/material';
import { EmployeesList } from './components/EmployeesList/EmployeesList';
import { IEmployee, useGetUsersQuery, userSlice } from 'entities/user';
import { useDispatch } from 'react-redux';
import AddIcon from '@mui/icons-material/Add';
import { useNavigate } from 'react-router-dom';
import { routes } from 'shared/routes';
import { useTypedSelector } from '@packages/shared/src/types';

export const Employees: FC = () => {
  const { data: users, isError, isLoading } = useGetUsersQuery();
  const dispatch = useDispatch();
  const employees = useTypedSelector(
    (state) => state.user?.employees?.filter((emp) => emp.userType === 'INDIVIDUAL') ?? []
  );

  const navigate = useNavigate();
  const toAddingEmployee = () => navigate(`${routes.addingEmployee}`);

  useEffect(() => {
    if (users) {
      dispatch(userSlice.actions.setUsersEmployee(users as IEmployee[]));
    }
  }, [users, dispatch]);

  let listContent;

  if (isLoading) {
    listContent = (
      <>
        <Typography variant='h6'>Загрузка сотрудников...</Typography>
        <CircularProgress />
      </>
    );
  } else if (isError) {
    listContent = (
      <Typography variant='h6' sx={{ textAlign: 'center', mt: 6 }}>
        Произошла ошибка при загрузке сотрудников
      </Typography>
    );
  } else {
    listContent = <EmployeesList employees={employees} />;
  }

  console.log(employees);
  return (
    <>
      <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 6, alignItems: 'center' }}>
        <Typography variant='h3'>Сотрудники</Typography>
        <Button
          onClick={toAddingEmployee}
          variant='contained'
          startIcon={<AddIcon />}
          sx={{ minWidth: 'fit-content', minHeight: '46px', alignSelf: 'flex-end' }}
        >
          Добавить сотрудника
        </Button>
      </Box>
      <Divider sx={{ my: 1, mt: 3 }} />
      {listContent}
    </>
  );
};
