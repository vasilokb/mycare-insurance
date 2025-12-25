import { Box, Button } from '@mui/material';
import { Map, Placemark, YMaps } from '@pbe/react-yandex-maps';
import { ContenierTitel } from 'pages/Offices/components/ContenierTitel';
import { MouseEventHandler } from 'react';
import { useFormContext } from 'react-hook-form';
import { CommonTextField } from 'shared/ui/FormFields/FormFields';
import { InputWrapper } from 'shared/ui/InputWrapper/InputWrapper';
interface Props {
  moveBackward: () => void;
  moveForward: () => void;
}
const API_KEY = 'e381b4cf-c02d-4a8a-a686-80627843db86';
export const StepTwoOffices = ({ moveBackward, moveForward }: Props) => {
  const handleBackward: MouseEventHandler<HTMLButtonElement> = () => {
    moveBackward();
  };
  const fields: string[] = [
    'country',
    'region',
    'cityName',
    'district',
    'street',
    'houseNumber',
    'buildNumber',
    'floor',
    'apartmentNumber',
    'geoLat',
    'geoLon',
  ];
  const { trigger, watch, setValue } = useFormContext();
  const handleNext = async () => {
    const isValidated = await trigger(fields);
    if (isValidated) {
      moveForward();
    }
  };
  const geoLat = watch('geoLat');
  const geoLon = watch('geoLon');

  const defaultState = {
    center: [geoLat, geoLon],
    zoom: 5,
  };
  const onClickMap = (e: { get: (arg0: string) => number[] }) => {
    const coords = e.get('coords');
    const numberGeoLat = coords[0].toString().replace(/(\.\d{6})(\d*)/, '$1');
    const numberGeoLon = coords[1].toString().replace(/(\.\d{6})(\d*)/, '$1');

    setValue('geoLat', numberGeoLat);
    setValue('geoLon', numberGeoLon);
  };
  return (
    <Box mt={5}>
      <ContenierTitel title='Адрес и местоположение' />
      <InputWrapper
        LeftInput={<CommonTextField name='country' rules={{ required: true }} />}
        RightInput={<CommonTextField name='region' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<CommonTextField name='cityName' rules={{ required: true }} />}
        RightInput={<CommonTextField name='district' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<CommonTextField name='street' rules={{ required: true }} />}
        RightInput={<CommonTextField name='houseNumber' rules={{ required: true }} />}
      />
      <InputWrapper
        LeftInput={<CommonTextField name='buildNumber' rules={{ required: false }} />}
        RightInput={<CommonTextField name='floor' rules={{ required: false }} />}
      />
      <InputWrapper
        LeftInput={<CommonTextField name='apartmentNumber' rules={{ required: false }} />}
        RightInput={null}
      />
      <ContenierTitel title='Место нахождение на карте' />
      <InputWrapper
        LeftInput={<CommonTextField name='geoLat' rules={{ required: true }} />}
        RightInput={<CommonTextField name='geoLon' rules={{ required: true }} />}
      />
      <Box sx={{ display: 'flex', justifyContent: 'center' }}>
        <YMaps
          query={{
            load: 'package.full',
            apikey: API_KEY,
          }}
        >
          <Map defaultState={defaultState} onClick={onClickMap}>
            <Placemark geometry={[geoLat, geoLon]} />
          </Map>
        </YMaps>
      </Box>

      <Box display='flex' justifyContent='space-between' m={3}>
        <Button type='button' variant='outlined' onClick={handleBackward}>
          Назад
        </Button>
        <Button type='button' variant='outlined' onClick={handleNext}>
          Продолжить
        </Button>
      </Box>
    </Box>
  );
};
