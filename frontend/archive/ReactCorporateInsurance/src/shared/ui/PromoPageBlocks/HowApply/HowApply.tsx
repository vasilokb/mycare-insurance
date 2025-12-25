import { Box, Typography } from '@mui/material';
import styles from './HowApply.module.scss';
import ShieldIcon from '/public/icons/shield.svg';

export const HowApply = () => {
  return (
    <Box component="section" className={styles.container}>
      <Typography className={styles.title} variant="h4" gutterBottom={true}>
        Как оформить полис
      </Typography>
      <div className={styles.wrapper}>
        <Box bgcolor="background.paper" component="p" className={styles.elem}>
          Заполните заявление на сайте
          <span className={styles.elemIconWrapper}>
            <span className={styles.elemIconNumber}>1</span>
            <ShieldIcon className={styles.elemIcon} />
          </span>
        </Box>
        <Box bgcolor="background.paper" component="p" className={styles.elem}>
          Оплатите полис банковской картой
          <span className={styles.elemIconWrapper}>
            <span className={styles.elemIconNumber}>2</span>
            <ShieldIcon className={styles.elemIcon} />
          </span>
        </Box>
        <Box bgcolor="background.paper" component="p" className={styles.elem}>
          Полис приходит на вашу электронную почту. Проверьте данные
          <span className={styles.elemIconWrapper}>
            <span className={styles.elemIconNumber}>3</span>
            <ShieldIcon className={styles.elemIcon} />
          </span>
        </Box>
      </div>
    </Box>
  );
};
