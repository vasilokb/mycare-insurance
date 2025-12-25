import { Box, Button, Typography } from '@mui/material';
import { FormEmployee } from './components/Form/FormEmployee';
import { useNavigate } from 'react-router-dom';

export const AddingEmployee = () => {
  const navigate = useNavigate();
  const handleCancel = () => {
    if (window.confirm('Вы уверены, что хотите выйти? Данные не будут сохранены')) {
      navigate(-1);
    }
  };

  return (
    <div>
      <Box sx={{ display: 'flex', justifyContent: 'space-between' }}>
        <Typography variant='h6'>Добавление нового сотрудника</Typography>
        <Button variant='outlined' sx={{ fontSize: '20px' }} onClick={handleCancel}>
          &times;
        </Button>
      </Box>
      <FormEmployee method='POST' />
    </div>
  );
};
