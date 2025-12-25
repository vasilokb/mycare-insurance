import { Typography } from '@mui/material';
import { FC } from 'react';
import { getDate, paymentFrequency, StringUtils } from 'shared/utils';
import { IDmsPolicy } from '../types';

interface IProps {
  policy: IDmsPolicy;
  remainingPayment: string;
}

export const DmsInsuranceDetails: FC<IProps> = ({ policy, remainingPayment }) => (
  <>
    <Typography>
      Период страхования:{' '}
      <span style={{ fontWeight: 'bold' }}>
        {getDate(policy.startDate)} - {getDate(policy.endDate)}
      </span>
    </Typography>
    <Typography>
      Страховая сумма: <span style={{ fontWeight: 'bold' }}>{StringUtils.toRub(policy?.cost)}</span>
    </Typography>
    <Typography>
      Стоимость: <span style={{ fontWeight: 'bold' }}>{StringUtils.toRub(policy?.cost)}</span>
    </Typography>
    <Typography>
      Переодичность оплаты:{' '}
      <span style={{ fontWeight: 'bold' }}>{paymentFrequency[policy.paymentFrequency]}</span>
    </Typography>
    <Typography>
      Сумма платежей: <span style={{ fontWeight: 'bold' }}>{remainingPayment}</span>
    </Typography>
  </>
);
