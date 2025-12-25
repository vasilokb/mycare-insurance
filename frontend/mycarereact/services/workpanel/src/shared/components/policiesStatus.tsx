import { FC, memo } from 'react';
import { TPaymentStatus } from 'shared/types';
import { getPoliciesStatus } from 'shared/utils';

import { Grid, Typography, TypographyProps } from '@mui/material';

interface IProps extends TypographyProps {
  status: TPaymentStatus;
}

const PoliciesStatus: FC<IProps> = ({ status, ...props }) => {
  const statusInfo = getPoliciesStatus(status);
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

export default memo(PoliciesStatus);
