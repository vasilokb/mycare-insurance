import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { SERVICES, ADDITIONAL_SERVICES } from './const';
import { motion } from 'framer-motion';
import { Price } from './components/Price';
import styles from './Info.module.scss';
import { InsuranceServices } from './components/InsuranceServices';

export const Info = () => {
  const { watch, getValues, formState } = useFormContext();

  const arrayField = ['program', 'visitCountry', 'travelDate', 'insuredBirthDate'];
  const [program, visitCountry, travelDate, insuredBirthDate] = watch(arrayField);

  //
  const isFilled =
    Boolean(visitCountry) &&
    Boolean(travelDate?.visitStartDate) &&
    Boolean(travelDate?.visitEndDate) &&
    Boolean(insuredBirthDate) &&
    travelDate?.visitEndDate > travelDate?.visitStartDate &&
    !arrayField.some((field) => field in formState.errors);
  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        {!isFilled && (
          <Typography variant='body2' component='p' className={styles.infoText}>
            Укажите данные страхового полиса, чтобы узнать цену
          </Typography>
        )}
        {isFilled && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant='body2' className={styles.infoText}>
              Страна посещения: <br />
              <Typography ml={1} fontWeight='bold' variant='subtitle1' component='span'>
                {getValues('visitCountry')}
              </Typography>
            </Typography>
          </motion.div>
        )}
        {isFilled && (
          <div>
            <InsuranceServices title='Предоставляемые услуги:' services={SERVICES} />
            <InsuranceServices title='Дополнительные услуги:' services={ADDITIONAL_SERVICES} />
          </div>
        )}
        {isFilled && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Price />
          </motion.div>
        )}
        {isFilled && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant='body2' component='p' className={styles.infoText}>
              Выбранный пакет:
            </Typography>
            <Typography fontWeight='bold' variant='body2' component='p' className={styles.infoText}>
              {program}
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
