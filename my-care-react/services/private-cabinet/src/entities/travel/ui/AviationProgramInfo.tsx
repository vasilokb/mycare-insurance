import { FC } from 'react';
import { Divider, Typography } from '@mui/material';

import { Card } from 'shared/ui';
import { IAvationProgram } from '../types';
import { aviationFlightPurpose } from '../const';
import { StringUtils } from 'shared/utils';

interface IProps {
  program: IAvationProgram;
}

const AviationProgramInfo: FC<IProps> = ({ program }) => {
  const { flightPurpose, amountCivilLiability } = program;

  return (
    <Card withScale={false}>
      <Typography variant="h5" textAlign="center">
        Общая информация
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>Цель полета: {aviationFlightPurpose[flightPurpose]}</Typography>
      <Typography>
        Сумма гражданской ответственности: {StringUtils.toRub(amountCivilLiability)}
      </Typography>
    </Card>
  );
};

export default AviationProgramInfo;
