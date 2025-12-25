import { Box, Typography } from '@mui/material';
import type { OfficeData } from 'pages/Map/citiesData';
import s from './styles.module.css';

type Props = {
  office: OfficeData;
  onClick: ({ geo_lat, geo_lon }: { geo_lat: string; geo_lon: string }) => void;
};

export const OfficeListItem = ({ office, onClick }: Props) => {
  return (
    <Box
      key={office.email}
      className={s.officeBox}
      onClick={() => onClick({ geo_lat: office.geo_lat, geo_lon: office.geo_lon })}
    >
      <Typography variant="body1">{office.office_name}</Typography>
      <Typography variant="body2">
        Адрес:{' '}
        {`${office.city.name}, ${office.street} ${office.house_number}${office.build_number ? `, ${office.build_number}` : ''}`}
      </Typography>
      <Typography variant="body2">{office.floor ? `Этаж: ${office.floor}` : ''}</Typography>
      <Typography variant="body2">
        {office.apartment_number ? `Офис: ${office.apartment_number}` : ''}
      </Typography>
      <Typography variant="body2">Телефон: {office.phone_number}</Typography>
      <Typography variant="body2">Email: {office.email}</Typography>
      <Typography variant="body2">Рабочие дни: {office.work_days}</Typography>
      <Typography variant="body2">
        Часы работы: {`${office.start_time} - ${office.end_time}`}
      </Typography>
    </Box>
  );
};
