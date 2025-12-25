import { FC } from 'react';

import { Divider, Grid, Typography } from '@mui/material';

import { getAddress } from 'shared/utils/getAddress';
import { getDate } from 'shared/utils/dateUtils';
import { InsuranceStatus } from 'shared/components';
import { StringUtils } from 'shared/utils';
import { IPropertyPolicy } from '../types';
import { propertyType } from '../const';

interface IProps {
  insurance: IPropertyPolicy;
}

const PropertyInsuranceItem: FC<IProps> = ({ insurance }) => {
  const { propertyId, address, cost, creationDate, insuranceStatus } = insurance;

  return (
    <>
      <Typography variant="h6" textAlign="center">
        {propertyType[propertyId.propertyType]}
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>{getAddress(address)}</Typography>
      <Typography>Сумма: {StringUtils.toRub(cost)}</Typography>
      <br />
      <Grid container gap={2}>
        <Grid item>
          <InsuranceStatus align="right" status={insuranceStatus} />
        </Grid>
        <Grid item>
          <Typography>{getDate(creationDate)}</Typography>
        </Grid>
      </Grid>
    </>
  );
};

export default PropertyInsuranceItem;
