import { useRef, useState } from 'react';
import {
  YMaps,
  Map as YMap,
  Placemark,
  GeolocationControl,
  Clusterer,
  ZoomControl,
} from '@pbe/react-yandex-maps';
import styles from './styles.module.css';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { Box, CircularProgress } from '@mui/material';
import { OurCytis } from './components/OurCytis/OurCytis';
import { useGetMyCity } from './hooks/useGetMyCity';
import { useGetInfoServiceQuery } from 'redux/service/GetInfoService';
import { SearchOffice } from './components/SearchOffice';
import { IMapOffices } from './types/MapTypes';

const API_KEY = 'e381b4cf-c02d-4a8a-a686-80627843db86';

export const MapOffices = () => {
  const { city } = useGetMyCity();
  const { data: offices, isError, isLoading } = useGetInfoServiceQuery('offices/');
  const [office, setOffice] = useState<IMapOffices[]>([]);
  const [Defoffice, setDefOffice] = useState({ geo_lat: 55.7558, geo_lon: 37.6173 });
  const mapRef = useRef(null);

  const handleOfficeClick = (office: { geo_lat: string; geo_lon: string }) => {
    const lat = Number.parseFloat(office.geo_lat);
    const lon = Number.parseFloat(office.geo_lon);
    if (mapRef.current) {
      setDefOffice({ geo_lat: lat, geo_lon: lon });
      mapRef.current.setCenter([lat, lon]);
    }
  };
  if (isLoading) return <CircularProgress />;
  if (isError)
    return (
      <Box sx={{ fontSize: '30px', textAlign: 'center' }}>
        Раздел с местоположением офисов временно недоступен
      </Box>
    );

  return (
    <PageWithAnimation>
      <Box
        sx={{
          width: '100%',
          display: 'flex',
          flexDirection: 'column',
          justifyContent: 'center',
          alignItems: 'center',
        }}
      >
        <Box component="h5">Ваш город: {city ? city : 'Москва'}</Box>
        <OurCytis setOffice={setOffice} />
        <SearchOffice office={office} handleOfficeClick={handleOfficeClick} />
        <YMaps
          query={{
            load: 'package.full',
            apikey: API_KEY,
          }}
        >
          <div className={styles.mapContainer}>
            <YMap
              instanceRef={(ref) => {
                mapRef.current = ref;
              }}
              state={{
                center: [Defoffice.geo_lat, Defoffice.geo_lon],
                zoom: 10,
                controls: [],
              }}
              width="50%"
              height="100%"
              modules={['control.ZoomControl']}
              style={{ width: '70vw', height: '70vh' }}
            >
              <Clusterer
                options={{
                  groupByCoordinates: false,
                  clusterDisableClickZoom: true,
                  clusterOpenBalloonOnClick: true,
                  preset: 'islands#invertedVioletClusterIcons',
                }}
              >
                {/* // отображает офисы на всей карте */}
                {offices.map((office) => {
                  const lat = Number.parseFloat(office.geo_lat);
                  const lon = Number.parseFloat(office.geo_lon);
                  return (
                    <Placemark
                      key={`${office.city.name}_${office.street}_${office.house_number}`}
                      geometry={[lat, lon]}
                      properties={{
                        balloonContent: `
                        <div>
                          <p>Название офиса: ${office.office_name}</p>
                          <p>Адрес: ${office.city.name}, ${office.street} ${office.house_number}</p>
                          <p>Телефон: ${office.phone_number}</p>
                          <p>Email: ${office.email}</p>
                          <p>Рабочие дни: ${office.work_days}</p>
                          <p>Часы: ${office.start_time} - ${office.end_time}</p>
                        </div>
                      `,
                      }}
                      options={{
                        iconColor: '#7e57c2',
                      }}
                      onClick={() =>
                        handleOfficeClick({ geo_lat: office.geo_lat, geo_lon: office.geo_lon })
                      }
                    />
                  );
                })}
              </Clusterer>
              <GeolocationControl options={{ float: 'right' }} />
              <ZoomControl
                options={{
                  position: {
                    right: 10,
                    top: 50,
                  },
                }}
              />
            </YMap>
          </div>
        </YMaps>
      </Box>
    </PageWithAnimation>
  );
};
