import { Box, Typography } from '@mui/material';
import styles from './Accident.module.scss';

export const Accident = () => {
  return (
    <Box component="section" className={styles.container}>
      <Typography component="h5" className={styles.title} variant="h4" gutterBottom={true}>
        Что делать, если произошел страховой случай?
      </Typography>
      <Typography variant="body1" gutterBottom={true}>
        Если возникли жалобы на состояние здоровья, обратитесь с паспортом и полисом добровольного
        страхования в любую клинику из списка включенных в вашу программу, они указаны в личном
        кабинете на сайте.
      </Typography>

      <Typography component="p" className={styles.boldText} variant="h5" gutterBottom={true}>
        Что делать, если произошел страховой случай?
      </Typography>

      <ul className={styles.list}>
        <li className={styles.listElement}>В какой медицинский центр лучше обратиться?</li>
        <li className={styles.listElement}>В какие дни и часы принимает специалист?</li>
        <li className={styles.listElement}>Какие услуги покрывает полис?</li>
        <li className={styles.listElement}>Какие услуги нужно оплатить самостоятельно?</li>
        <li className={styles.listElement}>
          Можно задать любой другой вопрос, связанный с получением медицинских услуг.
        </li>
      </ul>
    </Box>
  );
};
