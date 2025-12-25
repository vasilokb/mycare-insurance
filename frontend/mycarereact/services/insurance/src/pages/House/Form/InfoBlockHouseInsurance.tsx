import Typography from '@mui/material/Typography';
import { motion } from 'framer-motion';
import styles from 'pages/DMS/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';
import { createCorrectMonth } from 'pages/DMS/ApplicationFilling/components/InfoBlock/utils';
import { getPriceHouseInsurance } from 'pages/House/utils/getPriseHouseInsurance';
import { InfoBlockFilledInput } from 'pages/Travel/AutoPage/components/InfoBlockFilledInput';
import { useFormContext } from 'react-hook-form';

export const InfoBlockHouseInsurance = () => {
  const { watch, formState } = useFormContext();

  const arrayField = [
    'dateOfBirth',
    'cityFlat',
    'flatBirth',
    'walls',
    'location',
    'oldBuilding',
    'program',
    'paymentFrequency',
  ];

  const [
    dateOfBirth,
    cityFlat,
    flatBirth,
    walls,
    location,
    oldBuilding,
    program,
    paymentFrequency,
  ] = watch(arrayField);

  const isFilledForm =
    Boolean(dateOfBirth) &&
    Boolean(cityFlat) &&
    Boolean(flatBirth) &&
    Boolean(walls) &&
    Boolean(location) &&
    Boolean(oldBuilding) &&
    Boolean(program) &&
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
            <InfoBlockFilledInput title='Возраст владельца:' label={dateOfBirth} />
            <InfoBlockFilledInput title='Город:' label={cityFlat} />
            <InfoBlockFilledInput title='Год постройки дома:' label={flatBirth} />
            <InfoBlockFilledInput title='Стены:' label={walls} />
            <InfoBlockFilledInput title='Географическое расположение:' label={location} />
            <InfoBlockFilledInput title='Возраст имущества:' label={oldBuilding} />
            <InfoBlockFilledInput title='Программа:' label={program.split(',')[0]} />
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
                {getPriceHouseInsurance({
                  dateOfBirth,
                  cityFlat,
                  walls,
                  location,
                  oldBuilding,
                  program: program.split(',')[0],
                  paymentFrequency,
                })}{' '}
                ₽
              </Typography>
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
