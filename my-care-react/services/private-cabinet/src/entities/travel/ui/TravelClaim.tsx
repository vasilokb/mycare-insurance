import { FC, memo } from 'react';
import { Divider, Grid, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';

import { InsuranceStatus } from 'shared/components';
import { getDate, StringUtils } from 'shared/utils';
import { Card } from 'shared/ui';
import { routes } from 'shared/routes';
import { ITravelInsurance } from '../types';

interface IProps {
  claim: ITravelInsurance;
}

const TravelClaim: FC<IProps> = ({ claim }) => {
  const { aviationProgram, creationDate, insuranceStatus, cost, travelInsuranceId, sumInsured } =
    claim;

  const navigate = useNavigate();

  return (
    <Card onClick={() => navigate(routes.policies.travel + '/' + travelInsuranceId, {})}>
      <Typography variant="h6" textAlign="center">
        {aviationProgram ? 'Авиация' : 'Путешествия'}
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>Страховая выплата: {StringUtils.toRub(sumInsured)}</Typography>
      <Typography>Стоимость полиса: {StringUtils.toRub(cost)}</Typography>
      <br />
      <Grid container gap={2}>
        <Grid item>
          <InsuranceStatus align="right" status={insuranceStatus} />
        </Grid>
        <Grid item>
          <Typography>{getDate(creationDate)}</Typography>
        </Grid>
      </Grid>
    </Card>
  );
};

export default memo(TravelClaim);
