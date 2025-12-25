import { Box, Typography } from '@mui/material';
import style from './Offices.module.scss';
import { FormOffices } from './Form/FormOffices';
const office = {
  id: '',
  office_name: 'MyCare2',
  city: {
    id: '',
    country: 'Россия',
    region: 'Московская обл',
    district: 'Центральный',
    name: 'Москва',
  },
  street: 'Васильева',
  house_number: '12',
  build_number: '1',
  floor: '2',
  apartment_number: '201',
  phone_number: '+7(999)999-99-99',
  email: 'mail@mail.ru',
  geo_lat: '55.679514',
  geo_lon: '37.563565',
  work_days: '',
  start_time: '09:00',
  end_time: '18:00',
};

export const AddingOffice = () => {
  return (
    <Box className={style.offices} component='div'>
      <Typography variant='h6'>Добавление офиса компании</Typography>
      <FormOffices office={office} metod='POST' />
    </Box>
  );
};
