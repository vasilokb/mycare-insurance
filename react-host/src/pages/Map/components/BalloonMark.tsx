import { Placemark } from '@pbe/react-yandex-maps';
import type { OfficeData } from '../citiesData';

type Props = {
  office: OfficeData;
  onClick: (office: { geo_lat: string; geo_lon: string }) => void;
};

export const BalloonMark = ({ office, onClick }: Props) => {
  const lat = Number.parseFloat(office.geo_lat);
  const lon = Number.parseFloat(office.geo_lon);
  return (
    <Placemark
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
      onClick={() => onClick({ geo_lat: office.geo_lat, geo_lon: office.geo_lon })}
    />
  );
};
