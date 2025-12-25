import { FC, useMemo } from 'react';
import { Divider, Typography } from '@mui/material';

import { IPropertyPolicy } from 'entities/property';
import { Card, Conditions } from 'shared/ui';
import { getDate, paymentFrequency, StringUtils } from 'shared/utils';

interface IProps {
  policy: IPropertyPolicy;
}

const PropertyInsuranceConditions: FC<IProps> = ({ policy }) => {
  const remainingPayment: string = useMemo(() => {
    const remainingValue = policy?.cost - policy?.paymentSum;
    return remainingValue > 0
      ? `${StringUtils.toRub(policy?.paymentSum)} (осталось ${StringUtils.toRub(remainingValue)})`
      : 'Все выплачено';
  }, [policy?.cost, policy?.paymentSum]);

  return (
    <Card withScale={false}>
      <Typography variant="h5" textAlign="center">
        Условия страхования
      </Typography>
      <Divider sx={{ my: 1 }} />
      <Typography>
        Период страхования: {getDate(policy.startDate)} - {getDate(policy.endDate)}
      </Typography>
      <Typography>Страховая сумма: {StringUtils.toRub(policy?.sumInsured)}</Typography>
      <Typography>Стоимость: {StringUtils.toRub(policy?.cost)}</Typography>
      <Typography>Переодичность оплаты: {paymentFrequency[policy.paymentFrequency]}</Typography>
      <Typography>Сумма платежей: {remainingPayment}</Typography>
      <Divider sx={{ my: 1 }} />
      <Conditions
        conditions={[
          { condition: policy?.risksFlooding, label: 'От затоплений: ' },
          { condition: policy?.risksDisasters, label: 'От cтихийных бедствий: ' },
          { condition: policy?.risksTheft, label: 'От кражи: ' },
          { condition: policy?.risksFire, label: 'От пожаров: ' },
        ]}
        title="В программу включено страхование от:"
      />
    </Card>
  );
};

export default PropertyInsuranceConditions;
