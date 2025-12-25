import { Divider, Typography } from '@mui/material';
import { FC, useMemo } from 'react';

import { Card, Conditions } from 'shared/ui';
import { StringUtils } from 'shared/utils';
import { IDmsPolicy, IDmsProgram } from '../types';
import { DmsInsuranceDetails } from './DmsInsuranceDetails';

interface IProps {
  policy: IDmsPolicy;
  conditions: IDmsProgram;
}

const DmsInsuranceConditions: FC<IProps> = ({ policy, conditions }) => {
  const remainingPayment: string = useMemo(() => {
    const remainingValue = policy?.cost - policy?.payment_sum;
    return remainingValue > 0
      ? `${StringUtils.toRub(policy?.payment_sum)} (осталось ${StringUtils.toRub(remainingValue)})`
      : 'Все выплачено';
  }, [policy?.cost, policy?.payment_sum]);

  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        Условия страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <DmsInsuranceDetails policy={policy} remainingPayment={remainingPayment} />
      <Divider sx={{ my: 1 }} />
      <Conditions
        conditions={[
          { condition: conditions?.ambulance, label: 'Скорая медицинская помощь: ' },
          { condition: conditions?.callingDoctor, label: 'Вызов врача на дом: ' },
          {
            condition: conditions?.clinicService,
            label: 'Амбулаторно-поликлиническое обслуживание: ',
          },
          { condition: conditions?.hospitalization, label: 'Экстренная госпитализация: ' },
          { condition: conditions?.stomatology, label: 'Стоматологическое обслуживание: ' },
        ]}
        title='В программу включено страхование от:'
      />
    </Card>
  );
};

export default DmsInsuranceConditions;
