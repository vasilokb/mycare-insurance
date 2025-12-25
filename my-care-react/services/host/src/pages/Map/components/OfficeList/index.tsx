import { useEffect, useState } from 'react';
import { Box, Drawer } from '@mui/material';
import { getOffices } from 'api/infoServiceApi';
import type { OfficeData } from 'pages/Map/citiesData';
import { OfficeListItem } from '../OfficeListItem';
import s from './styles.module.css';
import { Link } from 'react-router-dom';

interface Props {
  onOfficeClick: (office: { geo_lat: string; geo_lon: string }) => void;
}

export const OfficeList = ({ onOfficeClick }: Props) => {
  const [offices, setOffices] = useState<OfficeData[]>([]);
  const [open, setOpen] = useState(false);

  const toggleDrawer = () => {
    setOpen(!open);
  };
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
    <>
      <Box component="header" className={s.header}>
        <Link to="/">На главную</Link>
        <Box
          onClick={toggleDrawer}
          sx={{ marginTop: '15px', border: 'none' }}
          className={s.button}
          component="button"
        >
          {open ? 'Скрыть' : 'Показать'} наши офисы
        </Box>
      </Box>
      <Drawer anchor="left" open={open} onClose={toggleDrawer}>
        <Box component="main" className={s.main}>
          {offices.map((office) => (
            <OfficeListItem key={`${office.office_name}`} office={office} onClick={onOfficeClick} />
          ))}
        </Box>
      </Drawer>
    </>
  );
};
