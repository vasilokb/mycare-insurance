import { useEffect, useRef, useState } from 'react';
import {
  YMaps,
  Map as YMap,
  Placemark,
  GeolocationControl,
  Clusterer,
  ZoomControl,
} from '@pbe/react-yandex-maps';
import { getOffices } from 'api/infoServiceApi';
import type { OfficeData } from 'pages/Map/citiesData';
import styles from './styles.module.css';
import { PageWithAnimation } from 'shared/components/PageWithAnimation/PageWithAnimation';
import { OfficeList } from './components/OfficeList';

const API_KEY = 'e381b4cf-c02d-4a8a-a686-80627843db86';

export const MapOffices = () => {
  const mapRef = useRef(null);
  const [offices, setOffices] = useState<OfficeData[]>([]);

  useEffect(() => {
    const fetchOffices = async () => {
      try {
        const data = await getOffices();
        setOffices(Array.isArray(data) ? data : []);
      } catch (e) {
        // console.error('Ошибка загрузки офисов', e);
        setOffices([]);
      }
    };

    fetchOffices();
  }, []);
  const handleOfficeClick = (office: { geo_lat: string; geo_lon: string }) => {
    const lat = Number.parseFloat(office.geo_lat);
    const lon = Number.parseFloat(office.geo_lon);
    if (mapRef.current) {
      mapRef.current.setCenter([lat, lon]);
    }
  };

  return (
    <PageWithAnimation>
      <YMaps
        query={{
          load: 'package.full',
          apikey: API_KEY,
        }}
      >
        <div className={styles.mapContainer}>
          <OfficeList onOfficeClick={handleOfficeClick} />
          <YMap
            instanceRef={(ref) => {
              mapRef.current = ref;
            }}
            state={{
              center: [55.7558, 37.6173],
              zoom: 10,
              controls: [],
            }}
            width="50%"
            height="100%"
            modules={['control.ZoomControl']}
          >
            <Clusterer
              options={{
                groupByCoordinates: false,
                clusterDisableClickZoom: true,
                clusterOpenBalloonOnClick: true,
                preset: 'islands#invertedVioletClusterIcons',
              }}
            >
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
    </PageWithAnimation>
  );
};
