import { Typography } from '@mui/material';
import { InfoBlockFilledInput } from 'pages/Travel/AutoPage/components/InfoBlockFilledInput';
import { TypeInstalment } from '../types/EnumsAviation';
import { IGetPriceAviation } from '../types/TypesAviation';
import { getCellOnePay, getSumm } from './utilits';

export const PriceInsurance = (props: IGetPriceAviation) => {
  const paymentFrequency = TypeInstalment[props.paymentFrequency];
  const summ = getSumm(props);
  const cellOnePay = getCellOnePay(props);

  return (
    <Typography fontWeight='bold' mb={3} component='legend' variant='h6'>
      <InfoBlockFilledInput title='Количество платежей' label={paymentFrequency.toString()} />
      <InfoBlockFilledInput title='Сумма за один платёж' label={cellOnePay} />
      Итого: {summ.toFixed(2)}
    </Typography>
  );
};
