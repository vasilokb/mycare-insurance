import { Divider, Typography } from '@mui/material';
import { FC } from 'react';

import { Card } from 'shared/ui';
import { IAuto } from '../types';

interface IProps {
  auto?: IAuto;
}

const AutoInsuranceObject: FC<IProps> = ({ auto }) => {
  if (!auto) {
    return (
      <Card withScale={false}>
        <Typography variant='h5' textAlign='center'>
          Объект страхования
        </Typography>
        <Divider sx={{ my: 1 }} />
        <Typography>Данные об автомобиле отсутствуют</Typography>
      </Card>
    );
  }

  const {
    autoRegNumber,
    brand,
    category,
    model,
    modification,
    power,
    pts,
    registeredCity,
    vin,
    year,
  } = auto;

  const renderYear = () => {
    if (typeof year === 'string') {
      return year;
    }

    if (typeof year === 'object' && year?.value) {
      return year.value;
    }

    return '-';
  };

  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        Объект страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>
        Регистрационный номер: <span style={{ fontWeight: 'bold' }}>{autoRegNumber || '-'}</span>
      </Typography>
      <Typography>
        Город регистрации: <span style={{ fontWeight: 'bold' }}>{registeredCity || '-'}</span>
      </Typography>
      <Typography>
        ПТС: <span style={{ fontWeight: 'bold' }}>{pts || '-'}</span>
      </Typography>
      <Typography>
        VIN: <span style={{ fontWeight: 'bold' }}>{vin || '-'}</span>
      </Typography>
      <Typography>
        Категория авто: <span style={{ fontWeight: 'bold' }}>{category || '-'}</span>
      </Typography>
      <Typography>
        Марка авто: <span style={{ fontWeight: 'bold' }}>{brand || '-'}</span>
      </Typography>
      <Typography>
        Модель авто: <span style={{ fontWeight: 'bold' }}>{model}</span>
      </Typography>
      <Typography>
        Год выпуска: <span style={{ fontWeight: 'bold' }}>{renderYear()}</span>
      </Typography>
      <Typography>
        Тип кузова: <span style={{ fontWeight: 'bold' }}>{modification || '-'}</span>
      </Typography>
      <Typography>
        Мощность л/с: <span style={{ fontWeight: 'bold' }}>{power || '-'}</span>
      </Typography>
    </Card>
  );
};

export default AutoInsuranceObject;
