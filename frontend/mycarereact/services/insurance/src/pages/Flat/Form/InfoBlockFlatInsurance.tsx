import Typography from '@mui/material/Typography';
import { motion } from 'framer-motion';
import styles from 'pages/DMS/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';
import { createCorrectMonth } from 'pages/DMS/ApplicationFilling/components/InfoBlock/utils';
import { getPriceFlatInsurance } from 'pages/Flat/utils/getPriceFlatInsurance';
import { InfoBlockFilledInput } from 'pages/Travel/AutoPage/components/InfoBlockFilledInput';
import { useFormContext } from 'react-hook-form';

export const InfoBlockFlatInsurance = () => {
  const { watch, formState } = useFormContext();

  const arrayField = [
    'squareFlat',
    'cityFlat',
    'flatBirth',
    'priceFlat',
    'priceFinishing',
    'riskFlat',
    'paymentFrequency',
    'usageFlat',
  ];

  const [
    squareFlat,
    cityFlat,
    flatBirth,
    priceFlat,
    priceFinishing,
    riskFlat,
    paymentFrequency,
    usageFlat,
  ] = watch(arrayField);
  const riskFlatLength = riskFlat?.length ? riskFlat?.length : 0;
  const isFilledForm =
    Boolean(squareFlat) &&
    Boolean(cityFlat) &&
    Boolean(flatBirth) &&
    Boolean(priceFlat) &&
    Boolean(usageFlat) &&
    Boolean(priceFinishing) &&
    riskFlat?.length > 0 &&
    !arrayField.some((field) => field in formState.errors);

  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        {!isFilledForm && (
          <Typography variant='body2' component='p' className={styles.infoText}>
            Укажите данные страхового полиса, чтобы узнать цену
          </Typography>
        )}
        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <InfoBlockFilledInput title='Город:' label={cityFlat} />
            <InfoBlockFilledInput title='Площадь квартиры:' label={squareFlat} />
            <InfoBlockFilledInput title='Стоимость имущества:' label={priceFlat} />
            <InfoBlockFilledInput title='Год постройки дома:' label={flatBirth} />
            <InfoBlockFilledInput title='Стоимость отделки:' label={priceFinishing} />
            <InfoBlockFilledInput title='Покрываемые риски:' label={riskFlat} />
          </motion.div>
        )}

        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant='body2' component='p' className={styles.infoText}>
              Точный расчет за {paymentFrequency} {createCorrectMonth(paymentFrequency)}: <br />
              <Typography ml={1} fontWeight='bold' variant='subtitle1' component='span'>
                {getPriceFlatInsurance({
                  squareFlat,
                  cityFlat,
                  flatBirth,
                  priceFlat,
                  paymentFrequency,
                  priceFinishing,
                  riskFlatLength,
                })}
                ₽
              </Typography>
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
