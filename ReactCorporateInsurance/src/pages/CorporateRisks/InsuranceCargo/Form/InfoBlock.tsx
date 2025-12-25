import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { createCorrectMonth } from '../../helpers/createCorrectMonth';
import { motion } from 'framer-motion';
import { TYPE_PERIOD, CARGO_TYPES, REGION_DELIVERY, TRANSPORT_TYPE } from './const';
import { getPrice } from 'pages/CorporateRisks/InsuranceCargo/Form/helpers/getPrice';
import styles from '../../../FinancialRisks/ApplicationFilling/components/InfoBlock/InfoBlock.module.scss';

export const InfoBlock = ({ title }: string) => {
  const { watch, formState } = useFormContext();

  const arrayField = [
    'typePeriod',
    'cargoCost',
    'cargoType',
    'regionDelivery',
    'transportType',
    'paymentFrequency',
  ];

  const [typePeriod, cargoCost, cargoType, regionDelivery, transportType, paymentFrequency] =
    watch(arrayField);

  const isFilledForm =
    Boolean(typePeriod) &&
    Boolean(paymentFrequency) &&
    cargoCost &&
    cargoType &&
    regionDelivery &&
    transportType &&
    !arrayField.some((field) => field in formState.errors);

  const composeForPrice = {
    cargoType: cargoType,
    regionDelivery: regionDelivery,
    transportType: transportType,
    paymentFrequency: paymentFrequency,
  };

  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        <Typography variant="body2" component="h6" fontWeight="bold" className={styles.infoText}>
          {title}
        </Typography>

        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant="body2" className={styles.infoText}>
              Периодичность грузоперевозок: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {TYPE_PERIOD.find((el) => el.value === typePeriod).label}
              </Typography>
            </Typography>
            <Typography variant="body2" className={styles.infoText}>
              Стоимость груза: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {cargoCost}
              </Typography>
            </Typography>
            <Typography variant="body2" className={styles.infoText}>
              Тип груза: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {CARGO_TYPES.find((el) => el.value === cargoType).label}
              </Typography>
            </Typography>
            <Typography variant="body2" className={styles.infoText}>
              Регион доставки: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {REGION_DELIVERY.find((el) => el.value === regionDelivery).label}
              </Typography>
            </Typography>
            <Typography variant="body2" className={styles.infoText}>
              Тип транспорта: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {TRANSPORT_TYPE.find((el) => el.value === transportType).label}
              </Typography>
            </Typography>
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
                {getPrice(+cargoCost, composeForPrice)} ₽
              </Typography>
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
