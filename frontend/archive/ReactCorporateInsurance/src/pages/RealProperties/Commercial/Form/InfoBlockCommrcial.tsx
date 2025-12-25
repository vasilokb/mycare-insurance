import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { createCorrectMonth } from 'pages/CorporateRisks/helpers/createCorrectMonth';
import { motion } from 'framer-motion';
import { InfoBlockFilledInput } from 'pages/RealProperties/Buildings/Form/components/InfoBlockFilledInput';
import { getCommercialPrice } from 'pages/RealProperties/Commercial/utils/getCommercialPrice';
import styles from '../../../FinancialRisks/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';

export const InfoBlockCommrcial = () => {
  const { watch, formState } = useFormContext();
  const arrayField = [
    'insuranceCity',
    'typeOffice',
    'insuranceSquare',
    'typeRisk',
    'moveAbleTransport.insuranceSumMoveable',
    'paymentFrequency',
  ];
  const [
    insuranceCity,
    typeOffice,
    insuranceSquare,
    typeRisk,
    insuranceSumMoveable,
    paymentFrequency,
  ] = watch(arrayField);
  const textFire = typeRisk?.fire ? 'Пожар' : '';
  const textWater = typeRisk?.water ? 'Затопление' : '';
  const isFilledForm =
    Boolean(typeOffice) &&
    Boolean(insuranceCity) &&
    Boolean(typeOffice) &&
    Boolean(insuranceSquare) &&
    (typeRisk?.fire || typeRisk?.water) &&
    (insuranceSumMoveable ?? 1) > 0 &&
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
            <InfoBlockFilledInput
              key="Местонахождение:"
              title="Город страхования:"
              value={insuranceCity}
            />
            <InfoBlockFilledInput
              key="Тип коммерческой недвижимости:"
              title="Тип коммерческой недвижимости:"
              value={typeOffice}
            />
            <InfoBlockFilledInput
              key="Площадь помещения:"
              title="Площадь коммерческой недвижимости:"
              value={insuranceSquare}
            />
            <InfoBlockFilledInput
              key="Страховые риски:"
              title="Страховые риски:"
              value={`${textFire}${textFire && textWater ? ',' : ''} ${textWater}`}
            />
            {(insuranceSumMoveable ?? 0) > 0 && (
              <InfoBlockFilledInput
                key="Страховая сумма движимого имущества:"
                title="Страховая сумма движимого имущества:"
                value={insuranceSumMoveable}
              />
            )}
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
                {getCommercialPrice({
                  typeRiskFire: typeRisk.fire,
                  typeRiskWater: typeRisk.water,
                  city: insuranceCity,
                  typeOffice,
                  insuranceSumMoveable: insuranceSumMoveable ?? 0,
                  insuranceSquare,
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
