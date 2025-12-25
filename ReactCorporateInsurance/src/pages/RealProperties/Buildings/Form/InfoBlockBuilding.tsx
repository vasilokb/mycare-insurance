import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { createCorrectMonth } from 'pages/CorporateRisks/helpers/createCorrectMonth';
import { motion } from 'framer-motion';
import styles from '../../../FinancialRisks/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';
import { InfoBlockFilledInput } from 'pages/RealProperties/Buildings/Form/components/InfoBlockFilledInput';
import { getBuildingPrice } from 'pages/RealProperties/Buildings/Form/utils/getBuildingPrice';

export const InfoBlockBuilding = () => {
  const { watch, formState } = useFormContext();
  const arrayField = [
    'insuranceCity',
    'yearOfConstruction',
    'buildingsSquare',
    'typeRisk',
    'paymentFrequency',
  ];
  const [insuranceCity, yearOfConstruction, buildingsSquare, typeRisk, paymentFrequency] =
    watch(arrayField);

  const textFire = typeRisk?.fire ? 'Пожар' : '';
  const textWater = typeRisk?.water ? 'Затопление' : '';
  const isFilledForm =
    Boolean(insuranceCity) &&
    Boolean(yearOfConstruction) &&
    Boolean(buildingsSquare) &&
    (typeRisk?.fire || typeRisk?.water) &&
    !arrayField.some((field) => field in formState.errors);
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
            <InfoBlockFilledInput title="Город страхования:" value={insuranceCity} />
            <InfoBlockFilledInput title="Год постройки:" value={yearOfConstruction} />
            <InfoBlockFilledInput title="Площадь здания:" value={buildingsSquare} />
            <InfoBlockFilledInput
              title="Страховые риски:"
              value={`${textFire}${textFire && textWater ? ',' : ''} ${textWater}`}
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
                {getBuildingPrice(
                  typeRisk.fire,
                  typeRisk.water,
                  insuranceCity,
                  buildingsSquare,
                  yearOfConstruction,
                  paymentFrequency
                )}{' '}
                ₽
              </Typography>
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
