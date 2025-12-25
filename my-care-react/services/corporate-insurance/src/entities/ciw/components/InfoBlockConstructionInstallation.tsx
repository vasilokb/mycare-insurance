import { FC, memo } from 'react';
import { useFormContext } from 'react-hook-form';
import Typography from '@mui/material/Typography';
import { motion } from 'framer-motion';

import { InfoItem } from 'shared/ui';
import { createCorrectMonth } from 'shared/utils/Date/createCorrectMonth';

import { getSum } from '../lib/utils';

import styles from 'entities/financialRisks/components/InfoBlock/InfoBlock.module.scss';

const InfoBlockConstructionInstallation: FC = () => {
  const { watch } = useFormContext();

  const [insuranceCity, insuranceSquare, insuranceType, typeRisk, insuranceSum, paymentFrequency] =
    watch([
      'insuranceCity',
      'insuranceSquare',
      'insuranceType',
      'typeRisk',
      'insuranceSum',
      'paymentFrequency',
    ]);

  const isFilledForm =
    Boolean(insuranceCity) &&
    Boolean(insuranceSquare) &&
    Boolean(insuranceType) &&
    typeRisk &&
    insuranceSum;

  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <InfoItem label="Город страхования" value={insuranceCity} className={styles.infoText} />
            <InfoItem
              label="Площадь помещения"
              value={parseFloat(insuranceSquare)}
              className={styles.infoText}
            />
            <InfoItem label="Тип объекта" value={insuranceType} className={styles.infoText} />
            <InfoItem label="Тип риска" value={typeRisk} className={styles.infoText} />
            <InfoItem
              label="Страховая сумма"
              value={parseFloat(insuranceSum)}
              className={styles.infoText}
            />
          </motion.div>
        )}

        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant="body2" component="p" className={styles.infoText}>
              Точный расчет за {paymentFrequency} {createCorrectMonth(paymentFrequency)}: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {getSum(typeRisk, insuranceCity, insuranceSquare, insuranceSum, paymentFrequency)} ₽
              </Typography>
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};

export default memo(InfoBlockConstructionInstallation);
