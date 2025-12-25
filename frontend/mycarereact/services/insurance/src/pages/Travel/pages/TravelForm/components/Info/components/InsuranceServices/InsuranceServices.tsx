import Typography from '@mui/material/Typography';
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import { useFormContext } from 'react-hook-form';
import { AnimatePresence, motion } from 'framer-motion';
import { List, ListItem, ListItemIcon, ListItemText } from '@mui/material';
import { SERVICES, ADDITIONAL_SERVICES } from './../../const';
import styles from './../../Info.module.scss';

type Props = {
  title: string;
  services: typeof SERVICES | typeof ADDITIONAL_SERVICES;
};
export const InsuranceServices = ({ title, services }: Props) => {
  const { getValues } = useFormContext();

  return (
    <>
      <Typography variant='body2' component='p' className={styles.infoText}>
        {title}
      </Typography>
      <List>
        {services.map(({ name, label }) => {
          return (
            <AnimatePresence key={name} mode='wait'>
              {Boolean(getValues(name)) && (
                <motion.div
                  initial={{ opacity: 0, translateX: 40 }}
                  animate={{ opacity: 1, translateX: 0 }}
                  exit={{ opacity: 0, translateX: 40 }}
                >
                  <ListItem sx={{ fontSize: '18px' }} className={styles.listItem}>
                    <ListItemIcon className={styles.listItemMark} sx={{ color: 'primary.main' }}>
                      <CheckCircleOutlineIcon />
                    </ListItemIcon>
                    <ListItemText
                      className={styles.listItemText}
                      primary={<Typography className={styles.listItemText}>{label}</Typography>}
                    />
                  </ListItem>
                </motion.div>
              )}
            </AnimatePresence>
          );
        })}
      </List>
    </>
  );
};
