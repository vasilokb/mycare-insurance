import { FC, memo } from 'react';
import { Box, Typography } from '@mui/material';

import ShieldIcon from '/public/icons/shield.svg';
import styles from './HowUsePolicy.module.scss';

const HowUsePolicy: FC = () => {
  return (
    <Box component='section' className={styles.container}>
      <Typography className={styles.title} variant='h4' gutterBottom>
        Как воспользоваться полисом
      </Typography>
      <div className={styles.contentWrapper}>
        <Box className={styles.imageBox}>
          <div className={styles.imageWrapper}>
            <div className={styles.image}> </div>
          </div>
          <div className={styles.imageDecor}> </div>
        </Box>

        <Box className={styles.textBox}>
          <ol className={styles.list}>
            <Box bgcolor='background.paper' component='li' className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant='body1' gutterBottom>
                Зарегистрируйтесь в личном кабинете на сайте MyCare.com
              </Typography>
              <Typography className={styles.listElementText} variant='body1' gutterBottom>
                Понадобится паспорт, электронная почта и банковская карта для оплаты франшизы
              </Typography>
              <span className={styles.iconWrapper}>
                1
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
            <Box bgcolor='background.paper' component='li' className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant='body1' gutterBottom>
                Выберите клинику в Личном кабинете
              </Typography>
              <Typography className={styles.listElementText} variant='body1' gutterBottom>
                Позвоните по номеру +7 (495) 177-37-37 или в регистратуру клиники и запишитесь на
                удобное время
              </Typography>
              <span className={styles.iconWrapper}>
                2
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
            <Box bgcolor='background.paper' component='li' className={styles.listElement}>
              <Typography className={styles.listElementTitle} variant='body1' gutterBottom>
                Для вызова скорой или экстренной госпитализации
              </Typography>
              <Typography className={styles.listElementText} variant='body1' gutterBottom>
                Позвоните по телефону +7 (495) 177-37-37, назовите ФИО и номер полиса и опишите
                проблему
              </Typography>
              <span className={styles.iconWrapper}>
                3
                <ShieldIcon className={styles.icon} />
              </span>
            </Box>
          </ol>
        </Box>
      </div>
    </Box>
  );
};

export default memo(HowUsePolicy);
