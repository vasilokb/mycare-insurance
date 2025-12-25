import { Divider, Typography } from '@mui/material';
import { FC, useMemo } from 'react';

import { Card, Conditions } from 'shared/ui';
import { StringUtils } from 'shared/utils';
import { IAutoPolicy, IAutoProgram } from '../types';
import { AutoInsuranceDetails } from './AutoInsuranceDetails';

interface IProps {
  policy: IAutoPolicy;
  conditions: IAutoProgram;
}

const AutoInsuranceConditions: FC<IProps> = ({ policy, conditions }) => {
  const remainingPayment: string = useMemo(() => {
    const remainingValue = policy?.cost - policy?.paymentSum;
    return remainingValue > 0
      ? `${StringUtils.toRub(policy?.paymentSum)} (осталось ${StringUtils.toRub(remainingValue)})`
      : 'Все выплачено';
  }, [policy?.cost, policy?.paymentSum]);

  return (
    <Card withScale={false}>
      <Typography variant='h5' textAlign='center'>
        Условия страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <AutoInsuranceDetails policy={policy} remainingPayment={remainingPayment} />
      <Divider sx={{ my: 1 }} />
      <Conditions
        conditions={[
          { condition: conditions?.animalCollision, label: 'От столкновения с животными: ' },
          { condition: conditions?.autoTheft, label: 'От угона: ' },
          { condition: conditions?.fire, label: 'От возгорания: ' },
          { condition: conditions?.responsibility, label: 'Ответственности: ' },
          { condition: conditions?.trafficAccident, label: 'От ДТП: ' },
          { condition: conditions?.vandalism, label: 'От Вандализма: ' },
          { condition: conditions?.disaster, label: 'От природных катаклизмов: ' },
          { condition: conditions?.fallingObjects, label: 'От падения деревьев и пр: ' },
        ]}
        title='В программу включено страхование от:'
      />
    </Card>
  );
};

export default AutoInsuranceConditions;
