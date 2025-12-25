import { FC } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { useFormContext } from 'react-hook-form';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import { List, ListItem, ListItemIcon, ListItemText } from '@mui/material';
import Typography from '@mui/material/Typography';

import { SERVICES } from 'entities/financialRisks/const';

import { createCorrectMonth, getCurrentProgram, getSum } from './utils';

import styles from './InfoBlock.module.scss';

interface IProps {
  title: string;
}

export const InfoBlock: FC<IProps> = ({ title }) => {
  const { watch } = useFormContext();

  const [
    dateOfBirthOfInsured,
    insuranceCity,
    polyclinicServices,
    dentalCare,
    emergencyHospitalization,
    emergencyMedicalCare,
    callingDoctorAtHome,
    paymentFrequency,
  ] = watch([
    'dateOfBirthOfInsured',
    'insuranceCity',
    'polyclinicServices',
    'dentalCare',
    'emergencyHospitalization',
    'emergencyMedicalCare',
    'callingDoctorAtHome',
    'paymentFrequency',
  ]);

  const services: { name: keyof typeof SERVICES; value: boolean }[] = [
    { name: 'dentalCare', value: dentalCare },
    { name: 'emergencyHospitalization', value: emergencyHospitalization },
    { name: 'emergencyMedicalCare', value: emergencyMedicalCare },
    { name: 'polyclinicServices', value: polyclinicServices },
    { name: 'callingDoctorAtHome', value: callingDoctorAtHome },
  ];

  const isFilledForm = Boolean(dateOfBirthOfInsured) && Boolean(insuranceCity);
  const program = getCurrentProgram(dentalCare, emergencyHospitalization, emergencyMedicalCare);
  const fullAge = dateOfBirthOfInsured
    ? new Date().getFullYear() - dateOfBirthOfInsured.getFullYear()
    : 0;

  return (
    <div className={styles.infoBlock}>
      <div className={styles.stickyBlock}>
        {!isFilledForm && (
          <Typography variant='body2' component='p' className={styles.infoText}>
            {title}
          </Typography>
        )}
        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.8 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant='body2' className={styles.infoText}>
              Город страхования: <br />
              <Typography ml={1} fontWeight='bold' variant='subtitle1' component='span'>
                {insuranceCity}
              </Typography>
            </Typography>
          </motion.div>
        )}
        {isFilledForm && (
          <div>
            <Typography variant='body2' component='p' className={styles.infoText}>
              Предоставляемые услуги:
            </Typography>
            <List>
              {services.map(({ name, value }) => {
                return (
                  <AnimatePresence key={name} mode='wait'>
                    {Boolean(value) && (
                      <motion.div
                        initial={{ opacity: 0, translateX: 40 }}
                        animate={{ opacity: 1, translateX: 0 }}
                        exit={{ opacity: 0, translateX: 40 }}
                      >
                        <ListItem sx={{ fontSize: '18px' }} className={styles.listItem}>
                          <ListItemIcon
                            className={styles.listItemMark}
                            sx={{ color: 'primary.main' }}
                          >
                            <CheckCircleOutlineIcon />
                          </ListItemIcon>
                          <ListItemText
                            className={styles.listItemText}
                            primary={
                              <Typography className={styles.listItemText}>
                                {SERVICES[name].label}
                              </Typography>
                            }
                          />
                        </ListItem>
                      </motion.div>
                    )}
                  </AnimatePresence>
                );
              })}
            </List>
          </div>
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
                {getSum(program, insuranceCity, fullAge, paymentFrequency)} Р
              </Typography>
            </Typography>
          </motion.div>
        )}

        {isFilledForm && (
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            transition={{ duration: 0.5 }}
          >
            <Typography variant='body2' component='p' className={styles.infoText}>
              Рекомендуется пакет:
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
