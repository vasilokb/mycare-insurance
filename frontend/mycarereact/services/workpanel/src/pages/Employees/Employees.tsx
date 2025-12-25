import { FC } from 'react';
import { Box, Card, CardContent, CircularProgress, Typography } from '@mui/material';
import { useGetUsersQuery } from '@packages/shared/src/entities/user';

const Employees: FC = () => {
  const { data, isLoading, isError } = useGetUsersQuery();

  return (
    <>
      <Typography variant='h4'>Сотрудники</Typography>
      <br />
      {isLoading && (
        <Box display='flex' gap={2} alignItems='center'>
          <Typography variant='h6'>Загружаем список сотрудников…</Typography>
          <CircularProgress size={20} />
        </Box>
      )}
      {isError && (
        <Typography variant='h6' sx={{ textAlign: 'center', mt: 6 }}>
          Не удалось загрузить список сотрудников
        </Typography>
      )}
      {!isLoading && !isError && (
        <Box display='grid' gridTemplateColumns='repeat(auto-fill, minmax(260px, 1fr))' gap={2}>
          {(data as any[] | undefined)?.map((emp: any) => (
            <Card key={emp.id} variant='outlined' sx={{ borderRadius: 2 }}>
              <CardContent>
                <Typography variant='h6'>{emp.lastName} {emp.firstName}</Typography>
                <Typography color='text.secondary' fontSize={14}>{emp.position || 'Должность'}</Typography>
                <Typography color='text.secondary' fontSize={14}>{emp.department || 'Отдел'}</Typography>
                <Typography color='text.secondary' fontSize={14}>{emp.workEmail || emp.email}</Typography>
              </CardContent>
            </Card>
          ))}
        </Box>
      )}
    </>
  );
};

export default Employees;
