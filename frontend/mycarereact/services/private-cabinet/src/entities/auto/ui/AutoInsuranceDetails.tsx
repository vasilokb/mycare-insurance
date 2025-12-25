import { Typography } from '@mui/material';
import { FC } from 'react';
import { getDate, paymentFrequency, StringUtils } from 'shared/utils';
import { IAutoPolicy } from '../types';

interface IProps {
  policy: IAutoPolicy;
  remainingPayment: string;
}

export const AutoInsuranceDetails: FC<IProps> = ({ policy, remainingPayment }) => (
  <>
    <Typography>
      Период страхования:{' '}
      <span style={{ fontWeight: 'bold' }}>
        {getDate(policy.startDate)} - {getDate(policy.endDate)}
      </span>
    </Typography>
    <Typography>
      Страховая сумма:{' '}
      <span style={{ fontWeight: 'bold' }}>{StringUtils.toRub(policy?.sumInsured)}</span>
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
