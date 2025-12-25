import { Box, Typography, Button, Divider, Chip } from '@mui/material';
import DeleteOutlineIcon from '@mui/icons-material/DeleteOutline';
import InfoOutlinedIcon from '@mui/icons-material/InfoOutlined';

import { FC, memo } from 'react';
import { IUser } from 'entities/user';
import { formatDate } from 'shared/utils/date/dateUtils';

const EMPLOYEES_HEADERS: string[] = ['Дата регистрации', 'ФИО', 'E-mail', 'Статус', ''];

interface IProps {
  employee: IUser;
}

export const EmployeesListItem: FC<IProps> = ({ employee }) => {
  return (
    <Box
      sx={{
        borderRadius: '8px',
        overflow: 'hidden',
        borderLeft: '4px solid #4CAF50',
        backgroundColor: '#FAFAFA',
        p: 2,
        mb: 2,
        boxShadow: 1,
      }}
    >
      <Box display='flex' textAlign='center'>
        {EMPLOYEES_HEADERS.map((title, index) => (
          <Box
            key={index}
            flex={index < 4 ? 1 : '0 0 170px'}
            sx={{
              borderRight: index < 4 ? '1px solid #DCDCDC' : 'none',
              pr: 1,
              display: 'flex',
              justifyContent: index < 4 ? 'center' : 'flex-end',
              alignItems: 'center',
            }}
          >
            {index < 4 ? (
              <Typography fontWeight='bold'>{title}</Typography>
            ) : (
              <Button
                variant='outlined'
                color='inherit'
                size='small'
                startIcon={<DeleteOutlineIcon />}
              >
                Удалить
              </Button>
            )}
          </Box>
        ))}
      </Box>

      <Divider sx={{ my: 1 }} />

      {/* Контент */}
      <Box display='flex' alignItems='center' textAlign='center'>
        <Box flex={1} sx={{ borderRight: '1px solid #DCDCDC', pr: 1 }}>
          <Typography>{formatDate(employee.creationTime)}</Typography>
        </Box>
        <Box flex={1} sx={{ borderRight: '1px solid #DCDCDC', pr: 1 }}>
          <Typography>
            {`${employee.lastName} ${employee.firstName} ${employee.middleName}`}
          </Typography>
        </Box>
        <Box flex={1} sx={{ borderRight: '1px solid #DCDCDC', pr: 1 }}>
          <Typography>{employee.email}</Typography>
        </Box>
        <Box flex={1} sx={{ borderRight: '1px solid #DCDCDC', pr: 1 }}>
          <Chip
            label='Активный'
            sx={{
              backgroundColor: '#E8F5E9',
              color: '#4CAF50',
              fontWeight: 500,
              px: 2,
              py: 1,
              borderRadius: 1,
            }}
          />
        </Box>

        <Box
          sx={{
            width: 170,
            display: 'flex',
            justifyContent: 'flex-end',
            gap: 1,
          }}
        >
          <Button
            variant='outlined'
            size='small'
            color='secondary'
            startIcon={<InfoOutlinedIcon />}
            sx={{
              borderColor: '#C2185B',
              color: '#C2185B',
              '&:hover': {
                borderColor: '#AD1457',
                backgroundColor: '#FCE4EC',
              },
            }}
          >
            Подробнее
          </Button>
        </Box>
      </Box>
    </Box>
  );
};

export default memo(EmployeesListItem);
