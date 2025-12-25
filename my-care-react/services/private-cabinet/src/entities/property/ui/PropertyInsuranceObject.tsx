import { FC } from 'react';
import { Divider, Typography } from '@mui/material';

import { IProperty, propertyTypeWallMaterial, propertyUsageType } from 'entities/property';
import { Card } from 'shared/ui';
import { getFullAddress, StringUtils } from 'shared/utils';
import { IAddress } from 'shared/types';

interface IProps {
  property: IProperty;
  address: IAddress;
}

const PropertyInsuranceObject: FC<IProps> = ({ address, property }) => {
  return (
    <Card withScale={false}>
      <Typography variant="h5" textAlign="center">
        Объект страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>{getFullAddress(address)}</Typography>
      <Typography>
        Площадь: {property?.square} м<sup>2</sup>
      </Typography>
      <Typography>Год постройки: {property?.yearBuild}</Typography>
      <Typography>Стоимость отделки: {StringUtils.toRub(property?.costOfFinishing)}</Typography>
      <Typography>
        Стоимость внутренного имущества: {StringUtils.toRub(property?.costOfProperty)}
      </Typography>
      <Typography>Используется как: {propertyUsageType[property?.usage]}</Typography>
      <Typography>Тип стен: {propertyTypeWallMaterial[property?.wallMaterial]}</Typography>
      <Typography>
        Ответственность перед третьими лицами (соседи): {property?.thirdLiability ? 'Да' : 'Нет'}
      </Typography>
    </Card>
  );
};

export default PropertyInsuranceObject;
