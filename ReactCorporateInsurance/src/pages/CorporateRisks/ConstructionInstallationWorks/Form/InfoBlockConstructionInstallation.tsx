import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { getSum } from './utils';
import { createCorrectMonth } from 'pages/CorporateRisks/helpers/createCorrectMonth';
import { motion } from 'framer-motion';
import styles from '../../../FinancialRisks/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';

export const InfoBlockConstructionInstallation = () => {
  const { watch, formState } = useFormContext();
  const arrayField = [
    'insuranceCity',
    'insuranceSquare',
    'insuranceType',
    'typeRisk',
    'insuranceSum',
    'paymentFrequency',
  ];
  const [insuranceCity, insuranceSquare, insuranceType, typeRisk, insuranceSum, paymentFrequency] =
    watch(arrayField);

  const isFilledForm =
    Boolean(insuranceCity) &&
    Boolean(insuranceSquare) &&
    Boolean(insuranceType) &&
    typeRisk &&
    insuranceSum;
  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        {isFilledForm &&
          !Object.keys(formState.errors).map((key) => [key, formState.errors[key]]).length && (
            <motion.div
              initial={{ opacity: 0, scale: 0.8 }}
              animate={{ opacity: 1, scale: 1 }}
              exit={{ opacity: 0, scale: 0.8 }}
              transition={{ duration: 0.5 }}
            >
              <Typography variant="body2" className={styles.infoText}>
                Город страхования: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {insuranceCity}
                </Typography>
              </Typography>
              <Typography variant="body2" className={styles.infoText}>
                Площадь помещения: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {parseFloat(insuranceSquare)}
                </Typography>
              </Typography>
              <Typography variant="body2" className={styles.infoText}>
                Тип объекта: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {insuranceType}
                </Typography>
              </Typography>
              <Typography variant="body2" className={styles.infoText}>
                Тип риска: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {typeRisk}
                </Typography>
              </Typography>
              <Typography variant="body2" className={styles.infoText}>
                Страховая сумма: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {parseFloat(insuranceSum)}
                </Typography>
              </Typography>
            </motion.div>
          )}

        {isFilledForm &&
          !Object.keys(formState.errors).map((key) => [key, formState.errors[key]]).length && (
            <motion.div
              initial={{ opacity: 0, scale: 0.8 }}
              animate={{ opacity: 1, scale: 1 }}
              exit={{ opacity: 0, scale: 0.8 }}
              transition={{ duration: 0.5 }}
            >
              <Typography variant="body2" component="p" className={styles.infoText}>
                Точный расчет за {paymentFrequency} {createCorrectMonth(paymentFrequency)}: <br />
                <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                  {getSum(typeRisk, insuranceCity, insuranceSquare, insuranceSum, paymentFrequency)}{' '}
                  ₽
                </Typography>
              </Typography>
            </motion.div>
          )}
      </div>
    </div>
  );
};
