import { FC, useEffect, useRef, useState } from 'react';
import { Typography, useTheme } from '@mui/material';
import { Clusterer, FullscreenControl, Map, Placemark, ZoomControl } from '@pbe/react-yandex-maps';

import { IOffice, useOffices, workDays } from 'entities/info';

import { Card, Loader } from '@packages/shared/src/components';
import { phoneUtils } from '@packages/shared/src/utils';

import s from './MyMap.module.scss';

const DEFAULT_ZOOM = 9;
const DEFAULT_CENTER = [55.751574, 37.573856];
const MAP_ZOOM = 14;

const MyMap: FC = () => {
  const theme = useTheme();
  const { offices, isLoading } = useOffices();
  const [selectedOffice, setSelectedOffice] = useState<IOffice | null>(null);

  const mapRef = useRef<ymaps.Map>(null);

  const changeCenter = (coords: [number, number]) => {
    mapRef?.current?.setCenter?.(coords, MAP_ZOOM);
  };

  const onClickOffice = (office: IOffice) => {
    setSelectedOffice(office);
    changeCenter([office.geoLat, office.geoLon]);
  };

  useEffect(() => {
    selectedOffice && changeCenter([selectedOffice.geoLat, selectedOffice.geoLon]);
  }, [selectedOffice]);

  return (
    <>
      <Loader loading={isLoading} />
      {selectedOffice && (
        <Card className={s.card}>
          <Typography>Название офиса: {selectedOffice.officeName}</Typography>
          <Typography>
            Адрес: {selectedOffice.city.name}, {selectedOffice.street}, {selectedOffice.houseNumber}
          </Typography>
          <Typography>Телефон: {phoneUtils.getPhone(selectedOffice.phoneNumber)}</Typography>
          <Typography>Email: {selectedOffice.email}</Typography>
          <Typography>Рабочие дни: {workDays[selectedOffice.workDays]}</Typography>
          <Typography>
            Часы: {selectedOffice.startTimeWeekday} - {selectedOffice.endTimeWeekday}
          </Typography>
        </Card>
      )}
      <Map
        defaultState={{
          center: DEFAULT_CENTER,
          zoom: DEFAULT_ZOOM,
          controls: ['zoomControl'],
        }}
        instanceRef={mapRef}
        modules={[]}
        className={s.map}
        onClick={() => setSelectedOffice(null)}
      >
        <Clusterer
          options={{
            groupByCoordinates: false,
            preset: 'islands#invertedVioletClusterIcons',
          }}
        >
          {offices.map((office) => (
            <Placemark
              onClick={() => onClickOffice(office)}
              key={office.officeId}
              geometry={[office.geoLat, office.geoLon]}
              defaultOptions={{ iconColor: theme.palette.primary.main }}
            />
          ))}
        </Clusterer>
        <ZoomControl options={{}} />
        <FullscreenControl />
      </Map>
    </>
  );
};

export default MyMap;
