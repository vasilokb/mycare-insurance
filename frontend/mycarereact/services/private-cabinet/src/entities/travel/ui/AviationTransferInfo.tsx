import { FC } from 'react';
import { Divider, Typography } from '@mui/material';

import { Card } from 'shared/ui';
import { getDate, StringUtils } from 'shared/utils';
import { IAvationProgram } from '../types';
import { aviationAirCraftType } from '../const';

interface IProps {
  program: IAvationProgram;
}

const AviationTransferInfo: FC<IProps> = ({ program }) => {
  const { aircraft, peopleOnBoard, aircraftType } = program;
  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        Информация о перелете
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>Тип самолета: {aviationAirCraftType[aircraftType]}</Typography>
      <Typography>ФИО пилота: {aircraft?.operatorName}</Typography>
      <Typography>Бортовой номер: {aircraft?.registrationNumber}</Typography>
      <Typography>
        Номер сертификата летной годности самолета: {aircraft?.certificateNumber} (до{' '}
        {getDate(aircraft?.certificateValidity)})
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>Количество членов экипажа: {peopleOnBoard?.crewCount}</Typography>
      <Typography>
        Страховая сумма, приходящая на 1 члена экипажа:{' '}
        {StringUtils.toRub(peopleOnBoard?.amountOneCrew)}
      </Typography>
      <Typography>Колличество пассажирских мест: {peopleOnBoard?.passengersCount}</Typography>
      <Typography>
        Страховая сумма, приходящая на 1 пассажира:{' '}
        {StringUtils.toRub(peopleOnBoard?.amountOnePass)}{' '}
      </Typography>
    </Card>
  );
};

export default AviationTransferInfo;
