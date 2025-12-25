import Typography from '@mui/material/Typography';
import { useFormContext } from 'react-hook-form';
import { List, ListItem, ListItemIcon, ListItemText } from '@mui/material';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import { SERVICES } from './const';
import { AnimatePresence, motion } from 'framer-motion';
import { Price } from './components/Price';
import styles from './Info.module.scss';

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
          <Typography variant="body2" component="p" className={styles.infoText}>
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
            <Typography variant="body2" className={styles.infoText}>
              Страна посещения: <br />
              <Typography ml={1} fontWeight="bold" variant="subtitle1" component="span">
                {getValues('visitCountry')}
              </Typography>
            </Typography>
          </motion.div>
        )}
        {isFilled && (
          <div>
            <Typography variant="body2" component="p" className={styles.infoText}>
              Предоставляемые услуги:
            </Typography>
            <List>
              {SERVICES.map(({ name, label }) => {
                return (
                  <AnimatePresence key={name} mode="wait">
                    {Boolean(getValues(name)) && (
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
                              <Typography className={styles.listItemText}>{label}</Typography>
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
            <Typography variant="body2" component="p" className={styles.infoText}>
              Выбранный пакет:
            </Typography>
            <Typography fontWeight="bold" variant="body2" component="p" className={styles.infoText}>
              {program}
            </Typography>
          </motion.div>
        )}
      </div>
    </div>
  );
};
