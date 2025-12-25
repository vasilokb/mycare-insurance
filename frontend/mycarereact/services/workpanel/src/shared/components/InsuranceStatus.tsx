import { FC, memo } from 'react';
import { TInsuranceStatus } from '../types';
import { getInsuranceStatus } from '../../shared/utils/getInsuranceStatus';

import { Grid, Typography, TypographyProps } from '@mui/material';

interface IProps extends TypographyProps {
  status: TInsuranceStatus;
}

const InsuranceStatus: FC<IProps> = ({ status, ...props }) => {
  const statusInfo = getInsuranceStatus(status);
  const color = `status.${status?.toLocaleLowerCase()}`;

  return (
    <Grid container gap={1} alignItems='center'>
      <statusInfo.icon sx={{ color }} />
      <Typography {...props} textAlign='center' color={color}>
        {statusInfo.text}
      </Typography>
    </Grid>
  );
};

export default memo(InsuranceStatus);
