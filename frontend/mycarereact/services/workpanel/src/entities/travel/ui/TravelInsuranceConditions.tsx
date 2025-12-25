import { FC, useMemo } from 'react';
import { Divider, Typography } from '@mui/material';

import { Card, Conditions, ICondition } from 'shared/ui';
import { createProgramConditions, getDate, StringUtils } from 'shared/utils';
import { ITravelInsurance } from '../types';
import { aviationProgramm, travelInstalment, travelOptionPack, travelProgramm } from '../const';

interface IProps {
  claim: ITravelInsurance;
}

const getTravelConditions = (claim: ITravelInsurance): ICondition[] => {
  if (claim?.travelProgram) {
    const conditions: ICondition[] = createProgramConditions(travelProgramm, claim.travelProgram);
    const optionalConditions = createProgramConditions(
      travelOptionPack,
      claim.travelProgram?.optionsPack
    );

    return conditions.concat(optionalConditions);
  } else if (claim?.aviationProgram) {
    const conditions: ICondition[] = createProgramConditions(
      aviationProgramm,
      claim.aviationProgram
    );
    const optionalConditions = createProgramConditions(
      aviationProgramm,
      claim.aviationProgram?.peopleOnBoard
    );

    return conditions.concat(optionalConditions);
  }
  return [];
};

const TravelInsuranceConditions: FC<IProps> = ({ claim }) => {
  const { cost, sumInsured, instalment, startDate, endDate } = claim;

  const conditions = useMemo(() => getTravelConditions(claim), [claim]);

  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        Условия страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>
        Период страхования: {getDate(startDate)} - {getDate(endDate)}
      </Typography>
      <Typography>Стоимость полиса: {StringUtils.toRub(cost)}</Typography>
      <Typography>Страховая выплата: {StringUtils.toRub(sumInsured)}</Typography>
      {instalment && <Typography>Рассрочка: {travelInstalment[instalment]}</Typography>}
      <Divider sx={{ my: 1 }} />
      <Conditions conditions={conditions} title='В программу включено:' />
    </Card>
  );
};

export default TravelInsuranceConditions;
