import { Box, CircularProgress } from '@mui/material';
import { useState } from 'react';
import './index.css';
import { useGetInfoServiceQuery } from 'redux/service/GetInfoService';
import { citys, country } from 'pages/Map/utilits/utilits';
import { IMapOffices } from 'pages/Map/types/MapTypes';
interface Prop {
  setOffice: React.Dispatch<React.SetStateAction<IMapOffices[]>>;
}
export const OurCytis = (props: Prop) => {
  const { data: offices, isError, isLoading } = useGetInfoServiceQuery('offices/');
  const [togle, setTogle] = useState('');
  const [city, setCity] = useState([]);
  if (isLoading) return <CircularProgress />;
  if (isError) return <Box>Error</Box>;

  const targetOffice = (item: string) => {
    setTogle(item);
    const office = offices.filter((office) => office.city.name === item);
    props.setOffice(office);
  };
  const ChooseCountry = (item: string) => {
    setTogle(item);
    setCity(citys(offices, item));
  };
  const valid = (prop: string) => {
    return prop === togle ? 'varint2' : 'varint1';
  };

  return (
    <Box>
      <Box component="div" sx={{ fontSize: '20px', width: '70vw' }}>
        <Box component="h2" sx={{ fontSize: '20px', margin: '10px', width: '100%' }}>
          Наши офисы
        </Box>
        {country(offices).map((item) => (
          <Box
            component="span"
            key={item}
            sx={{ margin: '5px', border: 'none' }}
            onClick={() => {
              ChooseCountry(item);
            }}
            className={valid(item)}
          >
            {item}
          </Box>
        ))}
      </Box>
      {!city ? (
        <Box component="div" height="20px">
          {null}
        </Box>
      ) : (
        <Box component="div" height="20px" display="flex">
          {' '}
          {city.map((item) => (
            <Box
              component="span"
              key={item}
              sx={{ margin: '5px', border: 'none' }}
              onClick={() => {
                targetOffice(item);
              }}
              className={valid(item)}
            >
              {item}
            </Box>
          ))}
        </Box>
      )}
    </Box>
  );
};
