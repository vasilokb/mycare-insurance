import { FC } from 'react';
import { Divider, Tooltip, Typography } from '@mui/material';

import { Card } from 'shared/ui';
import { programType } from 'shared/utils';
import { ITravelProgram } from '../types';
import { travelCountry, travelSport } from '../const';

interface IProps {
  program: ITravelProgram;
}

const TravelProgramInfo: FC<IProps> = ({ program }) => {
  const { country, sport, travelProgramType } = program;
  return (
    <Card withScale={false}>
      <Typography variant="h5" textAlign="center">
        Информация о путешествии
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Tooltip title={travelCountry[country]}>
        <Typography>Страна: {country}</Typography>
      </Tooltip>
      <Typography>Планы: {travelSport[sport]}</Typography>
      <Typography>Тип программы: {programType[travelProgramType]}</Typography>
    </Card>
  );
};

export default TravelProgramInfo;
