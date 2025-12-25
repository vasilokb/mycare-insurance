import { useEffect, useState } from 'react';
import { Box, Typography } from '@mui/material';
import { getOffices } from 'api/infoServiceApi';
import type { OfficeData } from 'pages/Map/citiesData';
import { OfficeListItem } from '../OfficeListItem';
import s from './styles.module.css';

interface Props {
  onOfficeClick: (office: { geo_lat: string; geo_lon: string }) => void;
}

export const OfficeList = ({ onOfficeClick }: Props) => {
  const [offices, setOffices] = useState<OfficeData[]>([]);

  useEffect(() => {
    const fetchOffices = async () => {
      try {
        const officeData = await getOffices();
        setOffices(officeData);
      } catch (error) {
        // console.error('Error fetching office data:', error);
      }
    };

    fetchOffices();
  }, []);

  return (
    <Box className={s.container} bgcolor="halfVisiblePaper">
      <Box component="header" className={s.header} bgcolor="background.paper" boxShadow={1}>
        <Typography variant="h6" color="primary.main" gutterBottom={true}>
          Наши офисы
        </Typography>
      </Box>
      <Box component="main" className={s.main}>
        {offices.map((office) => (
          <OfficeListItem key={`${office.office_name}`} office={office} onClick={onOfficeClick} />
        ))}
      </Box>
    </Box>
  );
};
