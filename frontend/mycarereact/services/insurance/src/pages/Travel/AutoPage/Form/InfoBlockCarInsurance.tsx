import Typography from '@mui/material/Typography';
import { motion } from 'framer-motion';
import styles from 'pages/DMS/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';
import { createCorrectMonth } from 'pages/DMS/ApplicationFilling/components/InfoBlock/utils';
import { InfoBlockFilledInput } from 'pages/Travel/AutoPage/components/InfoBlockFilledInput';
import { getSumCarInsurance } from 'pages/Travel/AutoPage/utils/utils';
import { useFormContext } from 'react-hook-form';
import { getDayBetweenDate } from '../utils/utils';

export const InfoBlockCarInsurance = () => {
  const { watch } = useFormContext();

  const [
    carMake,
    carModel,
    carNumber,
    carBirth,
    carCountryRegistration,
    dateDeparture,
    dateReturn,
    typeInsurance,
    autoTypes,
    paymentFrequency,
  ] = watch([
    'carMake',
    'carModel',
    'carNumber',
    'carBirth',
    'carCountryRegistration',
    'dateDeparture',
    'dateReturn',
    'typeInsurance',
    'autoTypes',
    'paymentFrequency',
  ]);
  const isFilledForm =
    Boolean(carMake) &&
    Boolean(carModel) &&
    !!carNumber &&
    !!carBirth &&
    !!carCountryRegistration &&
    !!dateDeparture &&
    !!dateReturn &&
    !!typeInsurance &&
    !!autoTypes &&
    !!paymentFrequency &&
    getDayBetweenDate(dateDeparture, dateReturn) > 0;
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
            <InfoBlockFilledInput title='Марка автомобиля:' label={carMake} />
            <InfoBlockFilledInput title='Модель автомобиля:' label={carModel} />
            <InfoBlockFilledInput title='Гос. номер автомобиля:' label={carNumber} />
            <InfoBlockFilledInput title='Год выпуска:' label={carBirth} />
            <InfoBlockFilledInput title='Место регистрации:' label={carCountryRegistration} />
            <InfoBlockFilledInput title='Дата отправления:' label={dateDeparture} />
            <InfoBlockFilledInput title='Дата возвращения:' label={dateReturn} />
            <InfoBlockFilledInput title='Вид страхования:' label={typeInsurance} />
            <InfoBlockFilledInput title='Тариф' label={autoTypes} />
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
                {getSumCarInsurance({
                  carBirth,
                  carCountryRegistration,
                  typeInsurance,
                  autoTypes,
                  paymentFrequency,
                  dateDeparture,
                  dateReturn,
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
