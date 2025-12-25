import { Typography } from '@mui/material';
import { useFormContext } from 'react-hook-form';
import { getAgeCoef, getCountryCoef, getProgramCoef, getVisitDuration } from './utils';

export const Price = () => {
  const { watch } = useFormContext();
  const { insuredBirthDate, travelDate, visitCountry, program, paymentFrequency } = watch();
  const additionalService = watch([
    'cancelVisit',
    'accident',
    'personalBelongings',
    'apartment',
    'pregnancyComplication',
  ]);

  // eslint-disable-next-line consistent-return
  const FuncPaymentFrequency = (props: string) => {
    switch (props) {
      case '1 платёж':
        return 1;

      case '2 платёжа':
        return 6;

      case '3 платёжа':
        return 3;

      default:
        break;
    }
  };

  const coefAdditionalService = additionalService.reduce((acc, el) => {
    if (el) return acc + 0.1;
    return acc;
  }, 1);
  const price =
    (getAgeCoef(insuredBirthDate) *
      getCountryCoef(visitCountry) *
      getVisitDuration(travelDate?.visitStartDate, travelDate?.visitEndDate) *
      getProgramCoef(program) *
      coefAdditionalService.toFixed(1)) /
    FuncPaymentFrequency(paymentFrequency);

  return (
    <Typography variant='body1'>
      Точная стоимость{' '}
      {FuncPaymentFrequency(paymentFrequency) === 1
        ? `${price.toFixed(2)} ₽`
        : `за ${FuncPaymentFrequency(paymentFrequency)}  ${price.toFixed(2)}₽`}
    </Typography>
  );
};
